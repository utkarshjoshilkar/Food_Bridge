package com.foodbridge.backend.repository;

import com.foodbridge.backend.model.Donor;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface DonorRepository extends MongoRepository<Donor, String> {
    Optional<Donor> findByEmail(String email);
}
