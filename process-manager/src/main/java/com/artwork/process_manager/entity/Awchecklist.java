package com.artwork.process_manager.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "awchecklist")
public class Awchecklist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "awchklstid")
    private Integer awchklstid;

    @Column(name = "Description")
    private String description;

    @Column(name = "awlevelid")
    private Integer awlevelid; // Links to specific level (e.g., Only for QA)

    // Getters and Setters
    public Integer getAwchklstid() { return awchklstid; }
    public void setAwchklstid(Integer awchklstid) { this.awchklstid = awchklstid; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getAwlevelid() { return awlevelid; }
    public void setAwlevelid(Integer awlevelid) { this.awlevelid = awlevelid; }
}
