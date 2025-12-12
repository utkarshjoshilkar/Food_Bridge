package com.foodbridge.backend.service;

import com.foodbridge.backend.model.Donor;
import com.foodbridge.backend.model.Receiver;
import com.foodbridge.backend.repository.DonorRepository;
import com.foodbridge.backend.repository.ReceiverRepository;
import com.foodbridge.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private ReceiverRepository receiverRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    public Map<String, Object> registerDonor(Donor donor) {
        if (donorRepository.findByEmail(donor.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }
        donor.setPassword(passwordEncoder.encode(donor.getPassword()));
        donorRepository.save(donor);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Registration successful");
        return response;
    }

    public Map<String, Object> loginDonor(String email, String password) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        Donor donor = donorRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Donor not found"));

        String token = jwtUtil.generateToken(donor.getEmail());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login successful");
        response.put("success", true);
        response.put("token", token);
        response.put("user", donor);
        return response;
    }

    public Map<String, Object> registerReceiver(Receiver receiver) {
        if (receiverRepository.findByEmail(receiver.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }
        receiver.setPassword(passwordEncoder.encode(receiver.getPassword()));
        receiverRepository.save(receiver);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Registration successful");
        return response;
    }

    public Map<String, Object> loginReceiver(String email, String password) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        Receiver receiver = receiverRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        String token = jwtUtil.generateToken(receiver.getEmail());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login successful");
        response.put("success", true);
        response.put("token", token);
        response.put("user", receiver);
        return response;
    }
}
