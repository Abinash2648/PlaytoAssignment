package com.example.main.Services;

import org.springframework.stereotype.Service;

import com.example.main.Entities.Comment;
import com.example.main.Entities.LikeE;
import com.example.main.Entities.Post;
import com.example.main.Entities.User;
import com.example.main.Repositories.LikeRepo;

import jakarta.transaction.Transactional;

@Service
public class LikeServ {
	private final LikeRepo likeRepo;
	
	public LikeServ(LikeRepo likeRepo) {
        this.likeRepo = likeRepo;
    }

	
	@Transactional
	public void like(User user, Post post, Comment comment) {

	    if (post == null && comment == null) {
	        throw new IllegalArgumentException("Either postId or commentId must be provided");
	    }

	    // ---- IMPORTANT CHECK BEFORE INSERT ----
	    if (post != null) {
	        boolean alreadyLikedPost = likeRepo.existsByUserAndPost(user, post);
	        if (alreadyLikedPost) {
	            System.out.println("User already liked this post");
	            return;   // STOP HERE
	        }
	    }

	    if (comment != null) {
	        boolean alreadyLikedComment = likeRepo.existsByUserAndComment(user, comment);
	        if (alreadyLikedComment) {
	            System.out.println("User already liked this comment");
	            return;   // STOP HERE
	        }
	    }

	    LikeE like = new LikeE();
	    like.setUser(user);
	    like.setPost(post);
	    like.setComment(comment);

	    likeRepo.save(like);
	}



}
