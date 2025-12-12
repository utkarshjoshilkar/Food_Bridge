package com.foodbridge.backend.repository;

import com.foodbridge.backend.model.Food;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface FoodRepository extends MongoRepository<Food, String> {
    List<Food> findByDonorId(String donorId);
}
