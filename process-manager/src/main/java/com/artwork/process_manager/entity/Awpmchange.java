package com.artwork.process_manager.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "awpmchange")
public class Awpmchange {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "awpmchangeid")
    private Integer awpmchangeid;

    @Column(name = "awfgid")
    private Integer awfgid;

    @Column(name = "ItemCd")
    private String itemCd;

    @Column(name = "ChangeDesc")
    private String changeDesc;

    @Column(name = "VersionNo")
    private String versionNo;

    @Column(name = "Status")
    private Integer status;

    @Column(name = "RequestedBy")
    private String requestedBy;

    @Column(name = "RequestDate")
    private LocalDate requestDate;

    @Column(name = "Remarks")
    private String remarks;

    // Handling the File Upload (BLOB)
    @Lob
    @Column(name = "Attachment", columnDefinition="LONGBLOB")
    private byte[] attachment;

    @Column(name = "AttachName")
    private String attachName;

    @Column(name = "IsNew", columnDefinition = "TINYINT")
    private Integer isNew; // 0 or 1

    @Column(name = "CreatedDtTm", insertable = false, updatable = false)
    private LocalDateTime createdDtTm;

    // Getters and Setters
    public Integer getAwpmchangeid() { return awpmchangeid; }
    public void setAwpmchangeid(Integer awpmchangeid) { this.awpmchangeid = awpmchangeid; }

    public Integer getAwfgid() { return awfgid; }
    public void setAwfgid(Integer awfgid) { this.awfgid = awfgid; }

    public String getItemCd() { return itemCd; }
    public void setItemCd(String itemCd) { this.itemCd = itemCd; }

    public String getChangeDesc() { return changeDesc; }
    public void setChangeDesc(String changeDesc) { this.changeDesc = changeDesc; }

    public String getVersionNo() { return versionNo; }
    public void setVersionNo(String versionNo) { this.versionNo = versionNo; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public String getRequestedBy() { return requestedBy; }
    public void setRequestedBy(String requestedBy) { this.requestedBy = requestedBy; }

    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public byte[] getAttachment() { return attachment; }
    public void setAttachment(byte[] attachment) { this.attachment = attachment; }

    public String getAttachName() { return attachName; }
    public void setAttachName(String attachName) { this.attachName = attachName; }

    public Integer getIsNew() { return isNew; }
    public void setIsNew(Integer isNew) { this.isNew = isNew; }

    @Column(name = "ResolvedDate")
    private LocalDate resolvedDate;

    // ... other fields ...

    // Getter and Setter
    public LocalDate getResolvedDate() { return resolvedDate; }
    public void setResolvedDate(LocalDate resolvedDate) { this.resolvedDate = resolvedDate; }
}
