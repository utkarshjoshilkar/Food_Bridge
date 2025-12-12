package com.foodbridge.backend.controller;

import com.foodbridge.backend.repository.DonorRepository;
import com.foodbridge.backend.repository.FoodRepository;
import com.foodbridge.backend.repository.ReceiverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private ReceiverRepository receiverRepository;

    @Autowired
    private FoodRepository foodRepository;

    @GetMapping
    public ResponseEntity<?> getAnalytics() {
        // Simple counts for now, as I don't have the exact Node logic
        long donorCount = donorRepository.count();
        long receiverCount = receiverRepository.count();
        long foodCount = foodRepository.count();

        return ResponseEntity.ok(Map.of(
                "success", true,
                "data", Map.of(
                        "donors", donorCount,
                        "receivers", receiverCount,
                        "foodListings", foodCount)));
    }
}
