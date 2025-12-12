package com.foodbridge.backend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Data
@Document(collection = "contacts")
public class Contact {
    @Id
    private String id;
    private String name;
    private String email;
    private String subject;
    private String message;
    private String status = "Pending"; // Pending, Responded, Closed
    private Date createdAt = new Date();
    private Date updatedAt = new Date();
}
