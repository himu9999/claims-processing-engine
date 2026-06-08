package com.claimsengine.claimsservice.repository;

import com.claimsengine.claimsservice.model.Claim;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClaimRepository extends MongoRepository<Claim, String> {
    // Custom query to find all claims belonging to a specific user
    List<Claim> findByUserId(Long userId);
}