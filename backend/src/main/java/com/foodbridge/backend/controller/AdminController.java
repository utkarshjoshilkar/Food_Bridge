package com.foodbridge.backend.controller;

import com.foodbridge.backend.model.Admin;
import com.foodbridge.backend.repository.AdminRepository;
import com.foodbridge.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        String password = payload.get("password");

        Admin admin = adminRepository.findByEmail(email).orElse(null);
        if (admin == null || !passwordEncoder.matches(password, admin.getPassword())) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Invalid credentials"));
        }

        String token = jwtUtil.generateToken(admin.getEmail());
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Login successful");
        response.put("token", token);
        response.put("user", admin);

        return ResponseEntity.ok(response);
    }
}
