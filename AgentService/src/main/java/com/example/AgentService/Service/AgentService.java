package com.example.AgentService.Service;

import com.example.AgentService.Entity.Agent;
import com.example.AgentService.Repository.AgentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgentService {

    private final AgentRepository repository;

    public AgentService(AgentRepository repository) {
        this.repository = repository;
    }

    // CREATE AGENT
    public Agent createAgent(Agent agent) {

        agent.setStatus("ACTIVE");

        return repository.save(agent);
    }

    // GET ALL AGENTS
    public List<Agent> getAllAgents() {

        return repository.findAll();
    }

    // GET AGENT BY ID
    public Agent getAgentById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent not found"));
    }

    // UPDATE AGENT
    public Agent updateAgent(Long id, Agent updatedAgent) {

        Agent existingAgent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        existingAgent.setAgentName(updatedAgent.getAgentName());
        existingAgent.setEmail(updatedAgent.getEmail());
        existingAgent.setPhone(updatedAgent.getPhone());
        existingAgent.setRegion(updatedAgent.getRegion());
        existingAgent.setCommissionPercentage(updatedAgent.getCommissionPercentage());

        return repository.save(existingAgent);
    }

    // DEACTIVATE AGENT
    public Agent deactivateAgent(Long id) {

        Agent agent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        agent.setStatus("INACTIVE");

        return repository.save(agent);
    }

    // DELETE AGENT
    public String deleteAgent(Long id) {

        repository.deleteById(id);

        return "Agent deleted successfully";
    }
}