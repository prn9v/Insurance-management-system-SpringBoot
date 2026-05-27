package com.example.ClaimService.Repository;

import com.example.ClaimService.Entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
}