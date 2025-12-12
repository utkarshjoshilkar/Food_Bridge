package com.foodbridge.backend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Data
@Document(collection = "receivers")
public class Receiver {
    @Id
    private String id;
    private String name;
    private String email;
    private String ngoDarpanID;
    private String location;
    private String description;
    private boolean is_donor = false;
    private Integer pincode;
    private String password;

    private Leader leader;
    private VerificationStatus verificationStatus = new VerificationStatus();

    @Data
    public static class Leader {
        private String name;
        private String phone;
        private String email;
    }

    @Data
    public static class VerificationStatus {
        private String status = "Pending"; // Pending, Verified, Rejected
        private String message;
        private Date verifiedAt;
    }
}
