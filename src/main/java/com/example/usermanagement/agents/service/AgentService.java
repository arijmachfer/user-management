package com.example.usermanagement.agents.service;

import com.example.usermanagement.agents.dto.AgentDto;
import com.example.usermanagement.agents.mapper.AgentMapper;
import com.example.usermanagement.agents.model.Agent;
import com.example.usermanagement.agents.model.Role;
import com.example.usermanagement.agents.model.enumeration.RoleName;
import com.example.usermanagement.agents.repository.AgentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class AgentService {
    private final AgentRepository repo;
    private final AgentMapper mapper;
    private final UserIdGenerator idGen;

    public AgentService(AgentRepository repo, AgentMapper mapper, UserIdGenerator idGen) {
        this.repo = repo;
        this.mapper = mapper;
        this.idGen = idGen;
    }

    @Transactional(readOnly = true)
    public List<AgentDto> list() {
        return repo.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public AgentDto get(String userId) {
        Agent agent = repo.findById(userId).orElseThrow(() -> new RuntimeException("Not found: " + userId));
        return mapper.toDto(agent);
    }

    public AgentDto create(AgentDto dto) {
        Agent agent = mapper.toEntity(dto);
        agent.setUserId(idGen.generate());
        agent.setCreatedAt(Instant.now());
        if (agent.getActive() == null) agent.setActive(true);
        Role role = new Role();
        role.setName(RoleName.ROLE_USER);
        agent.setRoles(Set.of(role));

        return mapper.toDto(repo.save(agent));
    }

    public AgentDto update(String userId, AgentDto dto) {
        Agent agent = repo.findById(userId).orElseThrow(() -> new RuntimeException("Not found: " + userId));
        mapper.updateFromDto(dto, agent);
        return mapper.toDto(repo.save(agent));
    }

    public void delete(String userId) {
        if (!repo.existsById(userId)) throw new RuntimeException("Not found: " + userId);
        repo.deleteById(userId);
    }
}
