package com.artwork.process_manager.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "awfg")
public class Awfg {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "awfgid")
    private Integer awfgid;

    @Column(name = "ItemCd", nullable = false, unique = true)
    private String itemCd;

    @Column(name = "ItemName")
    private String itemName;

    @Column(name = "Status")
    private Integer status; // 1=Open, 3=Pending, 5=Approved

    @Column(name = "ChgIni", columnDefinition = "TINYINT")
    private Integer chgIni;

    @Column(name = "AppvDate")
    private LocalDate appvDate;

    @Column(name = "Remarks")
    private String remarks;

    @Column(name = "IsRecClsd", columnDefinition = "TINYINT")
    private Boolean isRecClsd;

    // Audit fields
    @Column(name = "CreatedBy")
    private String createdBy;

    @Column(name = "CretedDtTm", insertable = false, updatable = false)
    private LocalDateTime cretedDtTm;

    @Column(name = "UpdatedBy")
    private String updatedBy;

    // Getters and Setters
    // (If you used Lombok, you could just add @Data at the top and skip these)

    public Integer getAwfgid() { return awfgid; }
    public void setAwfgid(Integer awfgid) { this.awfgid = awfgid; }

    public String getItemCd() { return itemCd; }
    public void setItemCd(String itemCd) { this.itemCd = itemCd; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Integer getChgIni() { return chgIni; }
    public void setChgIni(Integer chgIni) { this.chgIni = chgIni; }

    public LocalDate getAppvDate() { return appvDate; }
    public void setAppvDate(LocalDate appvDate) { this.appvDate = appvDate; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public Boolean getIsRecClsd() { return isRecClsd; }
    public void setIsRecClsd(Boolean isRecClsd) { this.isRecClsd = isRecClsd; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }
}
