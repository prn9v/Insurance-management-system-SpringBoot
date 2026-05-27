package com.example.ClaimService.feign;

import com.example.ClaimService.Dto.PolicyResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "POLICY-SERVICE")
public interface PolicyClient {

    @GetMapping("/policies/{id}")
    PolicyResponse getPolicyById(@PathVariable Long id);
}