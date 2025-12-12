package com.foodbridge.backend.controller;

import com.foodbridge.backend.model.Contact;
import com.foodbridge.backend.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    @Autowired
    private ContactService contactService;

    @PostMapping("/create")
    public ResponseEntity<?> createContact(@RequestBody Contact contact) {
        try {
            return ResponseEntity.ok(Map.of("success", true, "message", "Message sent successfully", "contact",
                    contactService.createContact(contact)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        }
    }
}
