package com.artwork.process_manager.service;

import com.artwork.process_manager.dto.TaskDto;
import com.artwork.process_manager.entity.Awfg;
import com.artwork.process_manager.entity.Awpmchange;
import com.artwork.process_manager.entity.Awpmchangedt;
import com.artwork.process_manager.repository.AwfgRepository;
import com.artwork.process_manager.repository.AwpmchangeRepository;
import com.artwork.process_manager.repository.AwpmchangedtRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private AwpmchangedtRepository dtRepository;
    @Autowired
    private AwpmchangeRepository headerRepository;
    @Autowired
    private AwfgRepository itemRepository;

    public List<TaskDto> getTasksForUser(String userId) {
        List<TaskDto> dashboardList = new ArrayList<>();

        // 1. Find all PENDING (Status 1) tasks for this user
        List<Awpmchangedt> myTasks = dtRepository.findByUseridAndStatus(userId, 1);

        // 2. Loop through and gather details
        for (Awpmchangedt task : myTasks) {
            TaskDto dto = new TaskDto();
            dto.setTaskId(task.getAwpmchangedtid());
            dto.setTaskStatus("Pending");
            dto.setAssignedTo(task.getUserid());

            // Get Header Info (Version, Desc)
            Awpmchange header = headerRepository.findById(task.getAwpmchangeid()).orElse(null);
            if (header != null) {
                dto.setVersionNo(header.getVersionNo());
                dto.setDescription(header.getChangeDesc());

                // Get Item Info (Code, Name)
                Awfg item = itemRepository.findById(header.getAwfgid()).orElse(null);
                if (item != null) {
                    dto.setItemCode(item.getItemCd());
                    dto.setItemName(item.getItemName());
                }
            }
            dashboardList.add(dto);
        }
        return dashboardList;
    }
}
