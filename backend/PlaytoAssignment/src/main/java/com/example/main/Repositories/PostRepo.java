package com.example.main.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.main.Entities.Post;

@Repository
public interface PostRepo extends JpaRepository<Post, Long> {
	 @Query("""
		        SELECT DISTINCT p
		        FROM Post p
		        JOIN FETCH p.author
		        LEFT JOIN FETCH p.comments
		        """)
	    List<Post> fetchFeed();

}
