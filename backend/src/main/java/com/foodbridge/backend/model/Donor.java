package com.foodbridge.backend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "donors")
public class Donor {
    @Id
    private String id;
    private String name;
    private String email;
    private String phone;
    private String location = "";
    private boolean is_donor = true;
    private Integer pincode;
    private String password;

    private FoodSource foodSource = new FoodSource();

    @Data
    public static class FoodSource {
        private String sourceType = "";
        private String sourceName = "";
        private String sourceLocation = "";
        private Integer pincode;
    }
}
