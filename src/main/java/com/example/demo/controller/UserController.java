package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // ✅ Constructor Injection (Recommended)
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET /api/users/details
    @GetMapping("/details")
    public User getUser() {
        return userService.getUserDetails();
    }
}
