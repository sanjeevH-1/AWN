package com.artwork.process_manager.dto;

public class TaskDto {
    private Integer taskId;       // From awpmchangedt (The ID we need to approve)
    private String itemCode;      // From awfg
    private String itemName;      // From awfg
    private String versionNo;     // From awpmchange
    private String description;   // From awpmchange
    private String taskStatus;    // From awpmchangedt
    private String assignedTo;    // From awpmchangedt

    // Getters and Setters
    public Integer getTaskId() { return taskId; }
    public void setTaskId(Integer taskId) { this.taskId = taskId; }

    public String getItemCode() { return itemCode; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getVersionNo() { return versionNo; }
    public void setVersionNo(String versionNo) { this.versionNo = versionNo; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTaskStatus() { return taskStatus; }
    public void setTaskStatus(String taskStatus) { this.taskStatus = taskStatus; }

    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }
}
