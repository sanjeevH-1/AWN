package com.artwork.process_manager.service;

import com.artwork.process_manager.dto.ChecklistDto;
import com.artwork.process_manager.entity.*;
import com.artwork.process_manager.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AwpmchangeService {

    // --- 1. Repository Injections ---
    @Autowired private AwpmchangeRepository repository;           // Header (The Request)
    @Autowired private AwlevelRepository levelRepository;         // Master Levels
    @Autowired private AwpmchangedtRepository dtRepository;       // Transaction Workflow (Tasks)
    @Autowired private AwchecklistRepository checklistMasterRepo; // Master Questions
    @Autowired private AwchgchklistRepository checklistTxRepo;    // Transaction Checkboxes
    @Autowired private AwfgRepository awfgRepository;             // Sales Order Items
    @Autowired private AwpmRepository masterLibraryRepo;          // Master Library (Golden Copy)

    // --- 2. Create Request & Generate Workflow ---
    @Transactional
    public void saveChangeRequest(Awpmchange changeRequest, MultipartFile file) throws IOException {

        // A. Handle File Upload
        if (file != null && !file.isEmpty()) {
            changeRequest.setAttachment(file.getBytes());
            changeRequest.setAttachName(file.getOriginalFilename());
        }

        // B. Set System Defaults (Fixing Database Constraints)
        changeRequest.setRequestDate(LocalDate.now());
        changeRequest.setStatus(1); // 1 = Initiated
        changeRequest.setRemarks(""); // Fix for NOT NULL constraint
        changeRequest.setResolvedDate(LocalDate.of(1900, 1, 1)); // Fix for NOT NULL constraint (Dummy Date)

        // C. Save Header to DB
        repository.save(changeRequest);

        // D. Generate Workflow (The "Relay Race")
        List<Awlevel> levels = levelRepository.findAll();
        boolean isFirstLevel = true;

        for (Awlevel level : levels) {
            Awpmchangedt task = new Awpmchangedt();

            task.setAwpmchangeid(changeRequest.getAwpmchangeid());
            task.setAwlevelId(level.getAwlevelId());
            task.setUserid(level.getUserId());
            task.setRemark("");

            // Logic: Only Level 1 is Active (1). Others are Locked (0).
            if (isFirstLevel) {
                task.setStatus(1);
                isFirstLevel = false;
            } else {
                task.setStatus(0);
            }

            // Save Task (Get ID for checklists)
            task = dtRepository.save(task);

            // E. Generate Checklists for this Task
            List<Awchecklist> questions = checklistMasterRepo.findByAwlevelid(level.getAwlevelId());
            for (Awchecklist q : questions) {
                Awchgchklist chk = new Awchgchklist();
                chk.setAwpmchangedtid(task.getAwpmchangedtid());
                chk.setAwchklstid(q.getAwchklstid());
                chk.setChekStatus(false);
                checklistTxRepo.save(chk);
            }
        }
    }

    // --- 3. Approve Task (Forwarding Logic) ---
    @Transactional
    public void approveTask(Integer taskId, String remarks) {
        // A. Mark Current Task as Approved
        Awpmchangedt currentTask = dtRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        currentTask.setStatus(5); // 5 = Approved
        currentTask.setRemark(remarks);
        dtRepository.save(currentTask);

        // B. Find Next Task
        Awpmchangedt nextTask = dtRepository.findFirstByAwpmchangeidAndAwlevelIdGreaterThanOrderByAwlevelIdAsc(
                currentTask.getAwpmchangeid(),
                currentTask.getAwlevelId()
        );

        if (nextTask != null) {
            // Activate Next User
            nextTask.setStatus(1); // 1 = Pending
            dtRepository.save(nextTask);
        } else {
            // No one else? This is the Final Approval.
            performFinalClosure(currentTask.getAwpmchangeid());
        }
    }

    // --- 4. Return Task (Backward Logic) ---
    @Transactional
    public void returnTask(Integer taskId, String remarks) {
        // A. Mark Current as Returned
        Awpmchangedt currentTask = dtRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        currentTask.setStatus(6); // 6 = Returned
        currentTask.setRemark(remarks);
        dtRepository.save(currentTask);

        // B. Find Previous Task
        Awpmchangedt prevTask = dtRepository.findFirstByAwpmchangeidAndAwlevelIdLessThanOrderByAwlevelIdDesc(
                currentTask.getAwpmchangeid(),
                currentTask.getAwlevelId()
        );

        if (prevTask != null) {
            // Activate Previous User
            prevTask.setStatus(1);
            dtRepository.save(prevTask);
        } else {
            // Sent back by Level 1 -> Update Header to "Under Revision"
            Awpmchange header = repository.findById(currentTask.getAwpmchangeid()).get();
            header.setStatus(3);
            repository.save(header);
        }
    }

    // --- 5. Final Closure (Private Helper) ---
    private void performFinalClosure(Integer changeId) {
        // A. Update Request Header
        Awpmchange header = repository.findById(changeId).get();
        header.setStatus(5);
        header.setResolvedDate(LocalDate.now());
        repository.save(header);

        // B. Update Sales Order Item (Awfg)
        Awfg item = awfgRepository.findById(header.getAwfgid()).orElse(null);
        if (item != null) {
            item.setStatus(5);
            item.setAppvDate(LocalDate.now());
            awfgRepository.save(item);
        }

        // C. Update Master Library (Awpm) - The "File Swap"
        Awpm masterRecord = masterLibraryRepo.findByItemCd(header.getItemCd()).orElse(new Awpm());

        masterRecord.setItemCd(header.getItemCd());
        masterRecord.setAwfgid(header.getAwfgid());
        masterRecord.setVersion(header.getVersionNo());
        masterRecord.setStatus(5);
        masterRecord.setAppvDate(LocalDate.now());
        masterRecord.setCurrentArtwork(header.getAttachment()); // Copy BLOB

        masterLibraryRepo.save(masterRecord);
    }

    // --- 6. Checklist Helpers (UI Support) ---
    public List<ChecklistDto> getChecklistForTask(Integer taskId) {
        List<ChecklistDto> dtoList = new ArrayList<>();
        List<Awchgchklist> txList = checklistTxRepo.findByAwpmchangedtid(taskId);

        for (Awchgchklist tx : txList) {
            Awchecklist master = checklistMasterRepo.findById(tx.getAwchklstid()).orElse(null);
            String desc = (master != null) ? master.getDescription() : "Unknown Check";
            dtoList.add(new ChecklistDto(tx.getAwchgchklistid(), desc, tx.getChekStatus()));
        }
        return dtoList;
    }

    @Transactional
    public void saveChecklistStatus(Integer taskId, List<Integer> checkedIds) {
        List<Awchgchklist> allRows = checklistTxRepo.findByAwpmchangedtid(taskId);
        for (Awchgchklist row : allRows) {
            if (checkedIds != null && checkedIds.contains(row.getAwchgchklistid())) {
                row.setChekStatus(true);
            } else {
                row.setChekStatus(false);
            }
            checklistTxRepo.save(row);
        }
    }

    // --- 7. Utility ---
    public Awpmchange findById(Integer id) {
        return repository.findById(id).orElse(null);
    }
}
