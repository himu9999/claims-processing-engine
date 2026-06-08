package com.claimsengine.claimsservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "claims") // Maps this class to a MongoDB collection
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Claim {

    @Id
    private String id; // MongoDB uses String (ObjectId) for IDs by default

    private Long userId; // Links back to the user in PostgreSQL
    private String claimType; // e.g., "VEHICLE", "MEDICAL"
    private String description;
    private BigDecimal claimAmount;
    private String status; // e.g., "PENDING", "APPROVED", "REJECTED"
    private LocalDateTime submissionDate;

}