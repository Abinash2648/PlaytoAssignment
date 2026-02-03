package com.example.main.Entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;

@Entity
@Table(
	name = "likes",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "post_id"}),
        @UniqueConstraint(columnNames = {"user_id", "comment_id"})
    }
)
public class LikeE{
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	 @ManyToOne
	    @JoinColumn(name = "user_id", nullable = false)
	    private User user;

	    @ManyToOne
	    @JoinColumn(name = "post_id",
        referencedColumnName = "id",
        foreignKey = @ForeignKey(name = "fk_like_post"))
	    private Post post;

	    @ManyToOne
	    @JoinColumn(name = "comment_id")
	    private Comment comment;


	    @CreationTimestamp
	    @Column(updatable = false)
	    private LocalDateTime createdAt;

		public LikeE() {
			super();
			// TODO Auto-generated constructor stub
		}

		public LikeE(Long id, User user, Post post, Comment comment, LocalDateTime createdAt) {
			super();
			this.id = id;
			this.user = user;
			this.post = post;
			this.comment = comment;
			this.createdAt = createdAt;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public User getUser() {
			return user;
		}

		public void setUser(User user) {
			this.user = user;
		}

		public Post getPost() {
			return post;
		}

		public void setPost(Post post) {
			this.post = post;
		}

		public Comment getComment() {
			return comment;
		}

		public void setComment(Comment comment) {
			this.comment = comment;
		}

		public LocalDateTime getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}
	    
	    
}
