package com.vasantha.secureauth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public ResponseEntity<?> dashboard() {
        return ResponseEntity.ok(Map.of(
            "message", "Welcome Admin! You have ADMIN access",
            "role", "ADMIN"
        ));
    }

    @GetMapping("/users")
    public ResponseEntity<?> users() {
        return ResponseEntity.ok(Map.of(
            "message", "Only ADMIN can see all users",
            "totalUsers", 2
        ));
    }
}
