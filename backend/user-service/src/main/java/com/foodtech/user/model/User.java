package com.foodtech.user.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "users")
public class User {
    @Id
    private String id;

    private String organizationName;

    @Indexed(unique = true)
    private String email;

    private String password;

    // Roles: ADMIN, VENDOR, RESTAURANT
    private String role;

    private boolean active = true;
}