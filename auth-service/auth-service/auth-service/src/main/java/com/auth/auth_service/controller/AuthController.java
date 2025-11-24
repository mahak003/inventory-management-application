package com.auth.auth_service.controller;

import com.auth.auth_service.model.User;
import com.auth.auth_service.service.JwtService;
import com.auth.auth_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    // REGISTER API
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        User saved = userService.register(user);
        return ResponseEntity.ok(saved);
    }

    // LOGIN API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        User existing = userService.findByUsername(user.getUsername());

        if (existing == null)
            return ResponseEntity.status(401).body("User not found");

        boolean match = userService.verifyPassword(user.getPassword(), existing.getPassword());

        if (!match)
            return ResponseEntity.status(401).body("Invalid password");

        // Generate JWT
        String token = jwtService.generateToken(existing.getUsername());

        return ResponseEntity.ok(token);
    }
}
