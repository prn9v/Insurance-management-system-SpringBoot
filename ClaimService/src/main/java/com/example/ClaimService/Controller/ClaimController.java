package com.example.ClaimService.Controller;

import com.example.ClaimService.Entity.Claim;
import com.example.ClaimService.Service.ClaimService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    private final ClaimService service;

    public ClaimController(ClaimService service) {
        this.service = service;
    }

    @PostMapping
    public Claim createClaim(@RequestBody Claim claim) {

        return service.createClaim(claim);
    }

    @GetMapping
    public List<Claim> getAllClaims() {

        return service.getAllClaims();
    }

    @GetMapping("/{id}")
    public Claim getClaimById(@PathVariable Long id) {

        return service.getClaimById(id);
    }

    @PutMapping("/{id}/verify")
    public Claim verifyClaim(@PathVariable Long id) {

        return service.verifyClaim(id);
    }

    @PutMapping("/{id}/reject")
    public Claim rejectClaim(@PathVariable Long id) {

        return service.rejectClaim(id);
    }
}