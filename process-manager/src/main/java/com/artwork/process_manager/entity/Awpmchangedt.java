package com.artwork.process_manager.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "awpmchangedt")
public class Awpmchangedt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "awpmchangedtid")
    private Integer awpmchangedtid;

    @Column(name = "awpmchangeid")
    private Integer awpmchangeid; // Link to Parent Header

    @Column(name = "awlevelId")
    private Integer awlevelId; // Link to Level Definition

    @Column(name = "Userid")
    private String userid; // Who is actually working on it

    @Column(name = "Status")
    private Integer status; // 1=Pending, 5=Approved, 6=Return

    @Column(name = "Remark")
    private String remark;

    @Column(name = "UpdatedDtTm", insertable = false, updatable = false)
    private LocalDateTime updatedDtTm;

    // Getters and Setters
    public Integer getAwpmchangedtid() { return awpmchangedtid; }
    public void setAwpmchangedtid(Integer awpmchangedtid) { this.awpmchangedtid = awpmchangedtid; }

    public Integer getAwpmchangeid() { return awpmchangeid; }
    public void setAwpmchangeid(Integer awpmchangeid) { this.awpmchangeid = awpmchangeid; }

    public Integer getAwlevelId() { return awlevelId; }
    public void setAwlevelId(Integer awlevelId) { this.awlevelId = awlevelId; }

    public String getUserid() { return userid; }
    public void setUserid(String userid) { this.userid = userid; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
