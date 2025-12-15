package com.artwork.process_manager.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "awpm")
public class Awpm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "awpmid")
    private Integer awpmid;

    @Column(name = "ItemCd")
    private String itemCd;

    @Column(name = "Version")
    private String version;

    @Column(name = "Status")
    private Integer status;

    @Column(name = "AppvDate")
    private LocalDate appvDate;

    // This is the "Golden Copy" of the artwork
    @Lob
    @Column(name = "CurrentArtwork", columnDefinition="LONGBLOB")
    private byte[] currentArtwork;

    @Column(name = "awfgid")
    private Integer awfgid;

    // Getters and Setters
    public Integer getAwpmid() { return awpmid; }
    public void setAwpmid(Integer awpmid) { this.awpmid = awpmid; }

    public String getItemCd() { return itemCd; }
    public void setItemCd(String itemCd) { this.itemCd = itemCd; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public LocalDate getAppvDate() { return appvDate; }
    public void setAppvDate(LocalDate appvDate) { this.appvDate = appvDate; }

    public byte[] getCurrentArtwork() { return currentArtwork; }
    public void setCurrentArtwork(byte[] currentArtwork) { this.currentArtwork = currentArtwork; }

    public Integer getAwfgid() { return awfgid; }
    public void setAwfgid(Integer awfgid) { this.awfgid = awfgid; }
}
