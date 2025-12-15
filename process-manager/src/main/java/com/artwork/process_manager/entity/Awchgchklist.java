package com.artwork.process_manager.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "awchgchklist")
public class Awchgchklist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "awchgchklistid")
    private Integer awchgchklistid;

    @Column(name = "awpmchangedtid")
    private Integer awpmchangedtid; // Links to the specific User Task

    @Column(name = "awchklstid")
    private Integer awchklstid; // Links to the Question ID

    @Column(name = "ChekStatus", columnDefinition = "TINYINT")
    private Boolean chekStatus; // True (1) = Checked, False (0) = Unchecked

    // Getters and Setters
    public Integer getAwchgchklistid() { return awchgchklistid; }
    public void setAwchgchklistid(Integer awchgchklistid) { this.awchgchklistid = awchgchklistid; }

    public Integer getAwpmchangedtid() { return awpmchangedtid; }
    public void setAwpmchangedtid(Integer awpmchangedtid) { this.awpmchangedtid = awpmchangedtid; }

    public Integer getAwchklstid() { return awchklstid; }
    public void setAwchklstid(Integer awchklstid) { this.awchklstid = awchklstid; }

    public Boolean getChekStatus() { return chekStatus; }
    public void setChekStatus(Boolean chekStatus) { this.chekStatus = chekStatus; }
}
