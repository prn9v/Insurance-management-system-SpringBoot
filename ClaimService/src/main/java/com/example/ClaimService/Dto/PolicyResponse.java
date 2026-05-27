package com.example.ClaimService.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PolicyResponse {

    private Long id;

    private String policyNumber;

    private String policyType;

    private Double premiumAmount;

    private Integer durationInMonths;

    private String coverageDetails;

    private String status;

    private Long customerId;
}