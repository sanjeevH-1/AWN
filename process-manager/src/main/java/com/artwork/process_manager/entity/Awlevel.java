package com.artwork.process_manager.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "awlevel")
public class Awlevel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "awlevelId")
    private Integer awlevelId;

    @Column(name = "AwLevel")
    private String awLevel; // e.g., "L1", "L2"

    @Column(name = "AwlevelDes")
    private String awLevelDes; // e.g., "Marketing", "QA"

    @Column(name = "UserId")
    private String userId; // The default user assigned to this level

    // Getters and Setters
    public Integer getAwlevelId() { return awlevelId; }
    public void setAwlevelId(Integer awlevelId) { this.awlevelId = awlevelId; }

    public String getAwLevel() { return awLevel; }
    public void setAwLevel(String awLevel) { this.awLevel = awLevel; }

    public String getAwLevelDes() { return awLevelDes; }
    public void setAwLevelDes(String awLevelDes) { this.awLevelDes = awLevelDes; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}
