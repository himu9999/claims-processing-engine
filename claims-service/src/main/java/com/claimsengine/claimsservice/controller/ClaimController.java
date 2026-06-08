package com.claimsengine.claimsservice.controller;

import com.claimsengine.claimsservice.dto.ClaimRequestDTO;
import com.claimsengine.claimsservice.model.Claim;
import com.claimsengine.claimsservice.service.ClaimService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/claims")
@RequiredArgsConstructor
public class ClaimController {

    private final ClaimService claimService;

    // POST endpoint to create a new claim
    @PostMapping
    public ResponseEntity<Claim> submitClaim(@RequestBody ClaimRequestDTO requestDTO) {
        Claim createdClaim = claimService.submitClaim(requestDTO);
        return new ResponseEntity<>(createdClaim, HttpStatus.CREATED);
    }

    // GET endpoint to fetch claims for a specific user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Claim>> getUserClaims(@PathVariable Long userId) {
        return ResponseEntity.ok(claimService.getClaimsByUserId(userId));
    }
}