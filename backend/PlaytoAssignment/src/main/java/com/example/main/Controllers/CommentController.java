package com.example.main.Controllers;

import org.springframework.web.bind.annotation.*;

import com.example.main.Entities.*;
import com.example.main.Repositories.*;
import com.example.main.dto.CommentRequest;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:3000")
public class CommentController {
	private final CommentRepo commentRepo;
    private final PostRepo postRepo;
    private final UserRepo userRepo;

    public CommentController(CommentRepo commentRepo,
                             PostRepo postRepo,
                             UserRepo userRepo) {
        this.commentRepo = commentRepo;
        this.postRepo = postRepo;
        this.userRepo = userRepo;
    }

    @PostMapping("/comments")
    public Comment createComment(@RequestBody CommentRequest req) {

        User user = userRepo.findById(req.getUserId()).orElseThrow();
        Post post = postRepo.findById(req.getPostId()).orElseThrow();

        Comment c = new Comment();
        c.setAuthor(user);
        c.setPost(post);
        c.setContent(req.getContent());

        return commentRepo.save(c);
    }

}
