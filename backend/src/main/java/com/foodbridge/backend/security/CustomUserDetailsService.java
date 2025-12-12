package com.foodbridge.backend.security;

import com.foodbridge.backend.model.Admin;
import com.foodbridge.backend.model.Donor;
import com.foodbridge.backend.model.Receiver;
import com.foodbridge.backend.repository.AdminRepository;
import com.foodbridge.backend.repository.DonorRepository;
import com.foodbridge.backend.repository.ReceiverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private ReceiverRepository receiverRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Try to find in Donors
        Optional<Donor> donor = donorRepository.findByEmail(email);
        if (donor.isPresent()) {
            return new User(donor.get().getEmail(), donor.get().getPassword(), new ArrayList<>());
        }

        // Try to find in Receivers
        Optional<Receiver> receiver = receiverRepository.findByEmail(email);
        if (receiver.isPresent()) {
            return new User(receiver.get().getEmail(), receiver.get().getPassword(), new ArrayList<>());
        }

        // Try to find in Admins
        Optional<Admin> admin = adminRepository.findByEmail(email);
        if (admin.isPresent()) {
            return new User(admin.get().getEmail(), admin.get().getPassword(), new ArrayList<>());
        }

        throw new UsernameNotFoundException("User not found with email: " + email);
    }
}
