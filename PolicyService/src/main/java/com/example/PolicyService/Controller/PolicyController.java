package com.example.PolicyService.Controller;

import com.example.PolicyService.Entity.Policy;
import com.example.PolicyService.Service.PolicyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/policies")
public class PolicyController {

    private final PolicyService service;

    public PolicyController(PolicyService service) {
        this.service = service;
    }

    // CREATE POLICY
    @PostMapping
    public Policy createPolicy(@RequestBody Policy policy) {

        return service.createPolicy(policy);
    }

    // GET ALL POLICIES
    @GetMapping
    public List<Policy> getAllPolicies() {

        return service.getAllPolicies();
    }

    // GET POLICY BY ID
    @GetMapping("/{id}")
    public Policy getPolicyById(@PathVariable Long id) {

        return service.getPolicyById(id);
    }

    // APPROVE POLICY
    @PutMapping("/{id}/approve")
    public Policy approvePolicy(@PathVariable Long id) {

        return service.approvePolicy(id);
    }

    // REJECT POLICY
    @PutMapping("/{id}/reject")
    public Policy rejectPolicy(@PathVariable Long id) {

        return service.rejectPolicy(id);
    }

    // DELETE POLICY
    @DeleteMapping("/{id}")
    public String deletePolicy(@PathVariable Long id) {

        return service.deletePolicy(id);
    }
}
