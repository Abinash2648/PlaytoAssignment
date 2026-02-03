package com.example.main.Controllers;

import org.springframework.web.bind.annotation.*;

import com.example.main.Entities.User;
import com.example.main.Repositories.UserRepo;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:3000")
public class UserController {
	private final UserRepo userRepo;

    public UserController(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userRepo.save(user);
    }

}
