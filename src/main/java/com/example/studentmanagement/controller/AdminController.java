package com.example.studentmanagement.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    // Only ADMIN can access this endpoint
    @GetMapping("/dashboard")
    public String getAdminDashboard() {
        return "Welcome to the Admin Dashboard!";
    }

    // Only ADMIN can perform this operation
    @GetMapping("/users")
    public String getAllUsers() {
        return "List of all users (restricted to admin)";
    }
}
