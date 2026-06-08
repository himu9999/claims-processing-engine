package com.claimsengine.claimsservice.service;

import com.claimsengine.claimsservice.dto.ClaimRequestDTO;
import com.claimsengine.claimsservice.model.Claim;
import com.claimsengine.claimsservice.repository.ClaimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate; // Ensure you import this
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final KafkaTemplate<String, String> kafkaTemplate; // The Megaphone

    public Claim submitClaim(ClaimRequestDTO requestDTO) {
        Claim newClaim = new Claim();
        newClaim.setUserId(requestDTO.getUserId());
        newClaim.setClaimType(requestDTO.getClaimType());
        newClaim.setDescription(requestDTO.getDescription());
        newClaim.setClaimAmount(requestDTO.getClaimAmount());
        newClaim.setStatus("PENDING");
        newClaim.setSubmissionDate(LocalDateTime.now());

        Claim savedClaim = claimRepository.save(newClaim);

        // Broadcast the event to a Kafka topic named "claim-events"
        String message = "New Claim Submitted! ID: " + savedClaim.getId() + " Amount: $" + savedClaim.getClaimAmount();
        kafkaTemplate.send("claim-events", message);

        return savedClaim;
    }

    public List<Claim> getClaimsByUserId(Long userId) {
        return claimRepository.findByUserId(userId);
    }
}