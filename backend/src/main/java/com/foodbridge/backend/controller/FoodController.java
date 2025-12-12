package com.foodbridge.backend.controller;

import com.foodbridge.backend.model.Food;
import com.foodbridge.backend.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/food")
public class FoodController {

    @Autowired
    private FoodService foodService;

    @Autowired
    private com.foodbridge.backend.repository.DonorRepository donorRepository;

    @PostMapping("/add")
    public ResponseEntity<?> addFood(@RequestBody Food food) {
        try {
            // Set donorId from authenticated user context
            org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder
                    .getContext().getAuthentication();
            String email = auth.getName();
            com.foodbridge.backend.model.Donor donor = donorRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Donor not found"));

            food.setDonorId(donor.getId());
            return ResponseEntity.ok(
                    Map.of("success", true, "message", "Food added successfully", "food", foodService.addFood(food)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllFoods() {
        return ResponseEntity.ok(Map.of("success", true, "foods", foodService.getAllFoods()));
    }

    @GetMapping("/donor/{donorId}")
    public ResponseEntity<?> getFoodsByDonor(@PathVariable String donorId) {
        return ResponseEntity.ok(Map.of("success", true, "foods", foodService.getFoodsByDonor(donorId)));
    }

    @GetMapping("/user-donations")
    public ResponseEntity<?> getUserDonations() {
        try {
            org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder
                    .getContext().getAuthentication();
            String email = auth.getName();
            com.foodbridge.backend.model.Donor donor = donorRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Donor not found"));

            return ResponseEntity.ok(Map.of("success", true, "foods", foodService.getFoodsByDonor(donor.getId())));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        }
    }
}
