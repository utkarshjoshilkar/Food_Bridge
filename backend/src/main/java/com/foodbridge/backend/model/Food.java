package com.foodbridge.backend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Data
@Document(collection = "foods")
public class Food {
    @Id
    private String id;
    private String donorId;
    private String name;
    private String phone;
    private Date date = new Date(); // Date of listing
    private Integer totalCount;
    private String status = "Pending"; // Pending, Accepted, Completed, Cancelled
    private String address;
    private String foodType; // Veg/Non-Veg
    private String description;
    private String pincode;
    private String expiryTime;
}
