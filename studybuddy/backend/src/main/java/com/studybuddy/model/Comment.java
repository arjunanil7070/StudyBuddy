package com.studybuddy.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;

@Entity
public class Comment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private Long postId;
    @NotBlank private String author;
    @Column(length=1500) @NotBlank private String content;
    private Instant createdAt = Instant.now();
    protected Comment() {}
    public Comment(Long postId, String author, String content){this.postId=postId;this.author=author;this.content=content;}
    public Long getId(){return id;} public Long getPostId(){return postId;} public String getAuthor(){return author;}
    public String getContent(){return content;} public Instant getCreatedAt(){return createdAt;}
}
