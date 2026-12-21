package com.studybuddy.controller;

import com.studybuddy.model.*;
import com.studybuddy.repository.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:5173"})
public class ApiController {
    private final StudyGroupRepository groups;
    private final PostRepository posts;
    private final CommentRepository comments;

    public ApiController(StudyGroupRepository groups, PostRepository posts, CommentRepository comments) {
        this.groups=groups; this.posts=posts; this.comments=comments;
    }

    @GetMapping("/groups") public List<StudyGroup> groups(){return groups.findAll();}
    @PostMapping("/groups") @ResponseStatus(HttpStatus.CREATED)
    public StudyGroup createGroup(@Valid @RequestBody GroupRequest r){
        return groups.save(new StudyGroup(r.name(), r.subject(), r.description(), "1 member", "purple"));
    }
    @GetMapping("/posts") public List<Post> posts(){return posts.findAllByOrderByCreatedAtDesc();}
    @PostMapping("/posts") @ResponseStatus(HttpStatus.CREATED)
    public Post createPost(@Valid @RequestBody PostRequest r){
        String groupName = r.groupId()==null ? "Community" : groups.findById(r.groupId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Study group not found")).getName();
        return posts.save(new Post(r.title(), r.content(), r.author(), groupName, r.category(), r.groupId(), 0));
    }
    @PostMapping("/posts/{id}/like")
    public Post like(@PathVariable Long id){
        Post p=posts.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        p.like(); return posts.save(p);
    }
    @GetMapping("/posts/{id}/comments")
    public List<Comment> comments(@PathVariable Long id){
        if(!posts.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return comments.findByPostIdOrderByCreatedAtAsc(id);
    }
    @PostMapping("/posts/{id}/comments") @ResponseStatus(HttpStatus.CREATED)
    public Comment addComment(@PathVariable Long id, @Valid @RequestBody CommentRequest r){
        if(!posts.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return comments.save(new Comment(id, r.author(), r.content()));
    }
    public record GroupRequest(@NotBlank String name, @NotBlank String subject, @NotBlank String description) {}
    public record PostRequest(@NotBlank String title, @NotBlank String content, @NotBlank String author, String category, Long groupId) {}
    public record CommentRequest(@NotBlank String author, @NotBlank String content) {}
}
