package com.studybuddy.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class StudyGroup {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank private String name;
    @NotBlank private String subject;
    @Column(length = 1200) private String description;
    private String members;
    private String theme;
    protected StudyGroup() {}
    public StudyGroup(String name, String subject, String description, String members, String theme) {
        this.name=name; this.subject=subject; this.description=description; this.members=members; this.theme=theme;
    }
    public Long getId(){return id;} public String getName(){return name;} public String getSubject(){return subject;}
    public String getDescription(){return description;} public String getMembers(){return members;} public String getTheme(){return theme;}
}
