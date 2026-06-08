package com.claimsengine.claimsservice.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data // Lombok automatically generates getters and setters
public class ClaimRequestDTO {
    private Long userId;
    private String claimType;
    private String description;
    private BigDecimal claimAmount;
}