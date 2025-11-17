package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> user) {

        String username = user.get("username");
        String password = user.get("password");

        if ("admin".equals(username) && "admin123".equals(password)) {
            return ResponseEntity.ok("SUCCESS");
        }

        return ResponseEntity.status(401).body("FAIL");
    }
}
