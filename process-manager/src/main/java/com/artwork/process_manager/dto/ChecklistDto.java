package com.artwork.process_manager.dto;

public class ChecklistDto {
    private Integer txId;       // The ID from awchgchklist (Transaction)
    private String description; // The text from awchecklist (Master)
    private Boolean isChecked;  // The status

    // Constructor
    public ChecklistDto(Integer txId, String description, Boolean isChecked) {
        this.txId = txId;
        this.description = description;
        this.isChecked = isChecked;
    }

    // Getters
    public Integer getTxId() { return txId; }
    public String getDescription() { return description; }
    public Boolean getIsChecked() { return isChecked; }
}
