package com.example.PolicyService.Service;

import com.example.PolicyService.Entity.Policy;
import com.example.PolicyService.Repository.PolicyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyService {

    private final PolicyRepository repository;

    public PolicyService(PolicyRepository repository) {
        this.repository = repository;
    }

    // CREATE POLICY
    public Policy createPolicy(Policy policy) {

        policy.setStatus("PENDING");

        return repository.save(policy);
    }

    // GET ALL POLICIES
    public List<Policy> getAllPolicies() {
        return repository.findAll();
    }

    // GET POLICY BY ID
    public Policy getPolicyById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found"));
    }

    // APPROVE POLICY
    public Policy approvePolicy(Long id) {

        Policy policy = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        policy.setStatus("APPROVED");

        return repository.save(policy);
    }

    // REJECT POLICY
    public Policy rejectPolicy(Long id) {

        Policy policy = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        policy.setStatus("REJECTED");

        return repository.save(policy);
    }

    // DELETE POLICY
    public String deletePolicy(Long id) {

        repository.deleteById(id);

        return "Policy deleted successfully";
    }
}