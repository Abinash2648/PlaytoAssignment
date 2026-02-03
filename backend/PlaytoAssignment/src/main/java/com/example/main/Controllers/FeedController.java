package com.example.main.Controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.main.Entities.Post;
import com.example.main.Repositories.PostRepo;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:3000")
public class FeedController {
	private final PostRepo postRepo;
	 public FeedController(PostRepo postRepo) {
	        this.postRepo = postRepo;
	    }


    @GetMapping("/feed")
    public List<Post> feed() {
        return postRepo.fetchFeed();
    }

}
