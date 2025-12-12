package com.foodbridge.backend.repository;

import com.foodbridge.backend.model.Receiver;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface ReceiverRepository extends MongoRepository<Receiver, String> {
    Optional<Receiver> findByEmail(String email);
}
