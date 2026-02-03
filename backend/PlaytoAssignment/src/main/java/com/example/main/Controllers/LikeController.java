package com.example.main.Controllers;

import org.springframework.web.bind.annotation.*;

import com.example.main.Entities.Comment;
import com.example.main.Entities.Post;
import com.example.main.Entities.User;
import com.example.main.Repositories.CommentRepo;
import com.example.main.Repositories.PostRepo;
import com.example.main.Repositories.UserRepo;
import com.example.main.Services.LikeServ;
import com.example.main.dto.LikeRequest;


@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:3000")
public class LikeController {
	 private final LikeServ likeServ;
	    private final UserRepo userRepo;
	    private final PostRepo postRepo;
	    private final CommentRepo commentRepo;
	    
	    public LikeController(
	            LikeServ likeServ,
	            UserRepo userRepo,
	            PostRepo postRepo,
	            CommentRepo commentRepo
	    ) {
	        this.likeServ = likeServ;
	        this.userRepo = userRepo;
	        this.postRepo = postRepo;
	        this.commentRepo = commentRepo;
	    }

	    @PostMapping("/like")
	    public void like(@RequestBody LikeRequest req) {

	        User user = userRepo.findById(req.getUserId()).orElseThrow();

	        Post post = req.getPostId() != null
	                ? postRepo.findById(req.getPostId()).orElse(null)
	                : null;

	        Comment comment = req.getCommentId() != null
	                ? commentRepo.findById(req.getCommentId()).orElse(null)
	                : null;

	        likeServ.like(user, post, comment);
	    }

}
