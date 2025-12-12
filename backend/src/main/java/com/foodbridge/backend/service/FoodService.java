package com.foodbridge.backend.service;

import com.foodbridge.backend.model.Food;
import com.foodbridge.backend.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FoodService {

    @Autowired
    private FoodRepository foodRepository;

    public Food addFood(Food food) {
        return foodRepository.save(food);
    }

    public List<Food> getAllFoods() {
        return foodRepository.findAll();
    }

    public List<Food> getFoodsByDonor(String donorId) {
        return foodRepository.findByDonorId(donorId);
    }

    public Food getFoodById(String id) {
        return foodRepository.findById(id).orElseThrow(() -> new RuntimeException("Food not found"));
    }

    public Food updateFood(String id, Food foodDetails) {
        Food food = getFoodById(id);
        food.setName(foodDetails.getName());
        food.setPhone(foodDetails.getPhone());
        food.setTotalCount(foodDetails.getTotalCount());
        food.setAddress(foodDetails.getAddress());
        food.setFoodType(foodDetails.getFoodType());
        food.setDescription(foodDetails.getDescription());
        food.setPincode(foodDetails.getPincode());
        food.setExpiryTime(foodDetails.getExpiryTime());
        return foodRepository.save(food);
    }

    public void deleteFood(String id) {
        foodRepository.deleteById(id);
    }
}
