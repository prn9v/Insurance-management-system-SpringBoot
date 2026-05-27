package com.example.AgentService.Controller;

import com.example.AgentService.Entity.Agent;
import com.example.AgentService.Service.AgentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agents")
public class AgentController {

    private final AgentService service;

    public AgentController(AgentService service) {
        this.service = service;
    }

    // CREATE AGENT
    @PostMapping
    public Agent createAgent(@RequestBody Agent agent) {

        return service.createAgent(agent);
    }

    // GET ALL AGENTS
    @GetMapping
    public List<Agent> getAllAgents() {

        return service.getAllAgents();
    }

    // GET AGENT BY ID
    @GetMapping("/{id}")
    public Agent getAgentById(@PathVariable Long id) {

        return service.getAgentById(id);
    }

    // UPDATE AGENT
    @PutMapping("/{id}")
    public Agent updateAgent(
            @PathVariable Long id,
            @RequestBody Agent agent) {

        return service.updateAgent(id, agent);
    }

    // DEACTIVATE AGENT
    @PutMapping("/{id}/deactivate")
    public Agent deactivateAgent(@PathVariable Long id) {

        return service.deactivateAgent(id);
    }

    // DELETE AGENT
    @DeleteMapping("/{id}")
    public String deleteAgent(@PathVariable Long id) {

        return service.deleteAgent(id);
    }
}