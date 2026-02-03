package com.example.main.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.main.Entities.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

}
