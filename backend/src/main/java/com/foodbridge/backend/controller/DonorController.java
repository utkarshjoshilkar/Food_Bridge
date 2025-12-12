package com.foodbridge.backend.controller;

import com.foodbridge.backend.model.Donor;
import com.foodbridge.backend.repository.DonorRepository;
import com.foodbridge.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/donor")
public class DonorController {

    @Autowired
    private AuthService authService;

    @Autowired
    private DonorRepository donorRepository;

    @PostMapping("/signup")
    public ResponseEntity<?> register(@RequestBody Donor donor) {
        try {
            return ResponseEntity.ok(authService.registerDonor(donor));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> payload) {
        try {
            return ResponseEntity.ok(authService.loginDonor(payload.get("email"), payload.get("password")));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getProfile() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        Donor donor = donorRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Donor not found"));
        // Don't modify the password in DB, creates a DTO response preferably, but for
        // now sending donor object is OK but password should be handled carefully.
        // Ideally we should return a DTO effectively masking password
        donor.setPassword(null);
        return ResponseEntity.ok(Map.of("success", true, "donor", donor));
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateProfile(@RequestBody Donor updateData) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        Donor donor = donorRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Donor not found"));

        if (updateData.getName() != null)
            donor.setName(updateData.getName());
        if (updateData.getPhone() != null)
            donor.setPhone(updateData.getPhone());
        if (updateData.getLocation() != null)
            donor.setLocation(updateData.getLocation());
        if (updateData.getPincode() != null)
            donor.setPincode(updateData.getPincode());
        // Handle nested fields if necessary or use a mapper

        donorRepository.save(donor);
        donor.setPassword(null);
        return ResponseEntity.ok(Map.of("success", true, "message", "Profile updated successfully", "donor", donor));
    }
}
