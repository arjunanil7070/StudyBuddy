package com.studybuddy.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;

@Entity
public class Post {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank private String title;
    @Column(length = 4000) @NotBlank private String content;
    @NotBlank private String author;
    private String groupName;
    private String category;
    private Long groupId;
    private int likes;
    private Instant createdAt = Instant.now();
    protected Post() {}
    public Post(String title, String content, String author, String groupName, String category, Long groupId, int likes) {
        this.title=title; this.content=content; this.author=author; this.groupName=groupName; this.category=category; this.groupId=groupId; this.likes=likes;
    }
    public Long getId(){return id;} public String getTitle(){return title;} public String getContent(){return content;}
    public String getAuthor(){return author;} public String getGroupName(){return groupName;} public String getCategory(){return category;}
    public Long getGroupId(){return groupId;} public int getLikes(){return likes;} public Instant getCreatedAt(){return createdAt;}
    public void like(){likes++;}
}
