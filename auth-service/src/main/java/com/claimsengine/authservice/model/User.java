package com.claimsengine.authservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users") // Names the table in PostgreSQL
@Data // Lombok: Auto-generates getters, setters, and toString
@NoArgsConstructor // Lombok: Auto-generates empty constructor
@AllArgsConstructor // Lombok: Auto-generates constructor with all fields
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password; // We will encrypt this later

    @Column(nullable = false)
    private String role; // e.g., "ROLE_USER" or "ROLE_ADMIN"
}