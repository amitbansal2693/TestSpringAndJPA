package com.example.demo.controller;

import com.example.demo.model.MyController;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

/**
 * @author amit.k.bansal
 *
 */
@MyController
@RequestMapping("/api/users")
@Service
@Repository
public class TestController {


    private final UserService userService;

    // ✅ Constructor Injection (Recommended)

    /**
     * Hello this is java doc
     * @param userService
     */
    @Autowired
    public TestController(UserService userService) {
        this.userService = userService;
    }

    // GET /api/users/details
    @GetMapping("/details")
    public User getUser() {
        return userService.getUserDetails();
    }
}
