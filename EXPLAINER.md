# EXPLAINER — Playto Engineering Challenge

This document explains the key technical decisions behind my implementation of the Playto Community Feed, including database design, leaderboard logic, and technology choices.

---

## 🚀 Why I chose **Spring Boot instead of Django**

Although the challenge suggested Django, I intentionally chose **Spring Boot** because:

### 1️⃣ **Stronger Type Safety**
Spring Boot (Java) provides:
- Compile-time type checking  
- Better error detection before runtime  
- More reliable enterprise applications  

Django (Python), being dynamically typed, can allow more runtime errors.

### 2️⃣ **Better Performance & Scalability**
Spring Boot is:
- Faster for high-load applications  
- Better suited for real-time systems  
- More memory efficient than Django in many cases  

Since this project involves:
- Frequent likes  
- Real-time leaderboard  
- Many nested comments  

Spring Boot was a better fit.

### 3️⃣ **Enterprise-Grade Architecture**
Spring Boot gives:
- Strong layering (Controller → Service → Repository → Entity)  
- Clean separation of concerns  
- Built-in transaction management  
- Better support for complex queries  

This made my system more maintainable and production-ready.

---

## 🌳 The Tree — How I Modeled Nested Comments

I used a **self-referencing table** in MySQL:

```sql
CREATE TABLE comments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    post_id BIGINT NOT NULL,
    author_id BIGINT NOT NULL,
    parent_id BIGINT NULL,
    content TEXT NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (parent_id) REFERENCES comments(id)
);
### How it works in practice

Each comment can:
- Belong to a **Post**
- Optionally belong to a **Parent Comment**

This creates a tree structure like:

Post  
 └── Comment A  
      └── Reply A1  
           └── Reply A1.1  
 └── Comment B  

In Spring Boot, I mapped this using:

@ManyToOne
@JoinColumn(name = "parent_id")
private Comment parent;

This allowed recursive nesting without duplicating data in multiple tables.
## 🧮 The Math — How Leaderboard is Calculated

I used this logic:

- Like on a Post = +5 points  
- Like on a Comment = +1 point  

Pseudo-SQL idea:

SELECT u.username,
SUM(
   CASE 
     WHEN l.post_id IS NOT NULL THEN 5
     WHEN l.comment_id IS NOT NULL THEN 1
   END
) AS score
FROM likes l
JOIN users u ON l.user_id = u.id
WHERE l.created_at >= NOW() - INTERVAL 24 HOUR
GROUP BY u.username
ORDER BY score DESC
LIMIT 5;
## 🤖 AI Audit — One Real Bug I Faced

Problem:
Initially, I was saving likes without checking duplicates.

This caused:
- Same user could like the same post multiple times
- Leaderboard got inflated

Fix:
I added a UNIQUE constraint in MySQL:

UNIQUE (user_id, post_id)
UNIQUE (user_id, comment_id)

Now:
- A user can like a post only once
- Data integrity is guaranteed
