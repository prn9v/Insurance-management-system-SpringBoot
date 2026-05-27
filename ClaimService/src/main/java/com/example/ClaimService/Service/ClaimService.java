package com.example.ClaimService.Service;


import com.example.ClaimService.Dto.PolicyResponse;
import com.example.ClaimService.Entity.Claim;
import com.example.ClaimService.Repository.ClaimRepository;
import com.example.ClaimService.feign.PolicyClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClaimService {

    private final ClaimRepository repository;

    private final PolicyClient policyClient;

    public ClaimService(
            ClaimRepository repository,
            PolicyClient policyClient) {

        this.repository = repository;
        this.policyClient = policyClient;
    }

    // CREATE CLAIM
    public Claim createClaim(Claim claim) {

        // CALL POLICY SERVICE
        PolicyResponse policy =
                policyClient.getPolicyById(claim.getPolicyId());

        // CHECK POLICY STATUS
        if (!policy.getStatus().equalsIgnoreCase("APPROVED")) {

            throw new RuntimeException(
                    "Claim cannot be created. Policy is not approved.");
        }

        claim.setStatus("SUBMITTED");

        return repository.save(claim);
    }

    // GET ALL CLAIMS
    public List<Claim> getAllClaims() {

        return repository.findAll();
    }

    // GET CLAIM BY ID
    public Claim getClaimById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Claim not found"));
    }

    // VERIFY CLAIM
    public Claim verifyClaim(Long id) {

        Claim claim = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Claim not found"));

        claim.setStatus("VERIFIED");

        return repository.save(claim);
    }

    // REJECT CLAIM
    public Claim rejectClaim(Long id) {

        Claim claim = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Claim not found"));

        claim.setStatus("REJECTED");

        return repository.save(claim);
    }
}