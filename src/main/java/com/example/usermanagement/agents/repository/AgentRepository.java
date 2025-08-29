package com.example.usermanagement.agents.repository;

import com.example.usermanagement.agents.model.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgentRepository extends JpaRepository<Agent, String> {
}
