package com.artwork.process_manager.controller;

import com.artwork.process_manager.entity.Awpmchangedt;
import com.artwork.process_manager.entity.Awpmchange;
import com.artwork.process_manager.repository.AwpmchangedtRepository;
import com.artwork.process_manager.repository.AwpmchangeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;
import com.artwork.process_manager.service.AwpmchangeService;

@Controller
public class TaskController {

    @Autowired
    private AwpmchangedtRepository taskRepo;

    @Autowired
    private AwpmchangeRepository headerRepo;

    @Autowired
    private AwpmchangeService workflowService;
    // ------------------------

    // 1. Show the Action Page
    @GetMapping("/artwork/task/view")
    public String viewTask(@RequestParam("taskId") Integer taskId, Model model) {

        Awpmchangedt task = taskRepo.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        Awpmchange header = headerRepo.findById(task.getAwpmchangeid()).orElse(null);

        // --- NEW LINE ---
        // Fetch the checklist and send to view
        model.addAttribute("checklists", workflowService.getChecklistForTask(taskId));
        // ----------------

        model.addAttribute("task", task);
        model.addAttribute("header", header);

        return "task_action";
    }

    // 2. Handle Approval (POST) - We will implement the complex logic in Step 12


    @PostMapping("/artwork/task/approve")
    public String approveTask(@RequestParam("taskId") Integer taskId,
                              @RequestParam("remarks") String remarks,
                              @RequestParam(value = "checkedIds", required = false) java.util.List<Integer> checkedIds) { // New Param

        // 1. Save Checklist Status first
        workflowService.saveChecklistStatus(taskId, checkedIds);

        // 2. Then Approve and Forward
        workflowService.approveTask(taskId, remarks);

        // ... rest of redirection logic ...
        Awpmchangedt task = taskRepo.findById(taskId).orElse(null);
        String currentUser = (task != null) ? task.getUserid() : "designer";
        return "redirect:/dashboard?user=" + currentUser;
    }

    @PostMapping("/artwork/task/return")
    public String returnTask(@RequestParam("taskId") Integer taskId,
                             @RequestParam("remarks") String remarks) {

        workflowService.returnTask(taskId, remarks);

        // Redirect to dashboard
        Awpmchangedt task = taskRepo.findById(taskId).orElse(null);
        String currentUser = (task != null) ? task.getUserid() : "designer";

        return "redirect:/dashboard?user=" + currentUser;
    }
}
