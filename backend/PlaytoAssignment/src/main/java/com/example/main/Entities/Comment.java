package com.example.main.Entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;

@Entity
@Table(name = "comments")
public class Comment {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	 @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "post_id", nullable = false)
	    private Post post;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "author_id", nullable = false)
	    private User author;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "parent_id")
	    private Comment parent;

	    @Column(nullable = false)
	    private String content;

	    @CreationTimestamp
	    @Column(updatable = false)
	    private LocalDateTime createdAt;
	public Comment() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Comment(Long id, Post post, User author, Comment parent, String content, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.post = post;
		this.author = author;
		this.parent = parent;
		this.content = content;
		this.createdAt = createdAt;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Post getPost() {
		return post;
	}
	public void setPost(Post post) {
		this.post = post;
	}
	public User getAuthor() {
		return author;
	}
	public void setAuthor(User author) {
		this.author = author;
	}
	public Comment getParent() {
		return parent;
	}
	public void setParent(Comment parent) {
		this.parent = parent;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    

}
