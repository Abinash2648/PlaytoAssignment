package com.example.main.Controllers;

import org.springframework.web.bind.annotation.*;

import com.example.main.Entities.Post;
import com.example.main.Entities.User;
import com.example.main.Repositories.PostRepo;
import com.example.main.Repositories.UserRepo;
import com.example.main.dto.CreatePostRequest;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:3000")
public class PostController {
	private final PostRepo postRepo;
    private final UserRepo userRepo;

    public PostController(PostRepo postRepo, UserRepo userRepo) {
        this.postRepo = postRepo;
        this.userRepo = userRepo;
    }

    @PostMapping("/posts")
    public Post createPost(@RequestBody CreatePostRequest request) {

        User user = userRepo.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = new Post();
        post.setAuthor(user);
        post.setContent(request.getContent());
     

        return postRepo.save(post);
    }

}
