package com.example.AgentService.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "agents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Agent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String agentName;

    @Column(unique = true)
    private String agentCode;

    private String email;

    private String phone;

    private String region;

    private Double commissionPercentage;

    private String status;
}