package com.cookconnect.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection = "customers")
public class Customer {
    @Id
    private String id;
    private String phoneNumber;
    private String name;
    private String address;
    private UserRole role;
    private LocalDateTime createdAt;

    public Customer() {
        this.createdAt = LocalDateTime.now();
        this.role = UserRole.CUSTOMER; // Default role
    }
}
