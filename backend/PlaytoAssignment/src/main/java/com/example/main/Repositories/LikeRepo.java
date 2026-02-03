package com.example.main.Repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.main.Entities.LikeE;
import com.example.main.Entities.*;

@Repository
public interface LikeRepo extends JpaRepository<LikeE, Long>{
	
	boolean existsByUserAndPost(User user, Post post);

	boolean existsByUserAndComment(User user, Comment comment);

	@Query("""
	        SELECT u.username,
	        SUM(
	          CASE
	            WHEN l.post IS NOT NULL THEN 5
	            WHEN l.comment IS NOT NULL THEN 1
	          END
	        )
	        FROM LikeE l
	        JOIN l.user u
	        WHERE l.createdAt >= :since
	        GROUP BY u.username
	        ORDER BY SUM(
	          CASE
	            WHEN l.post IS NOT NULL THEN 5
	            WHEN l.comment IS NOT NULL THEN 1
	          END
	        ) DESC
	    """)
	    List<Object[]> leaderboard(@Param("since") LocalDateTime since);
	    
	    

}
