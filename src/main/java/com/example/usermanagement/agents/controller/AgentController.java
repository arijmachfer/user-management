package com.example.usermanagement.agents.controller;

import com.example.usermanagement.agents.dto.AgentDto;
import com.example.usermanagement.agents.service.AgentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/v1")
public class AgentController {
    private final AgentService service;

    public AgentController(AgentService service) {
        this.service = service;
    }

    @GetMapping("/agents")
    public List<AgentDto> list() {
        return service.list();
    }

    @GetMapping("/{userId}")
    public AgentDto get(@PathVariable String userId) {
        return service.get(userId);
    }

    @PostMapping("/agent")
    public ResponseEntity<AgentDto> create(@RequestBody AgentDto dto) {
        if (dto.getUserId() != null) {
            ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(service.create(dto));
    }

    @PutMapping("/{userId}")
    public AgentDto update(@PathVariable String userId, @RequestBody AgentDto dto) {
        if (dto.getUserId() == null) {
            ResponseEntity.badRequest().build();
        }
        return service.update(userId, dto);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> delete(@PathVariable String userId) {
        if (userId == null) {
            ResponseEntity.badRequest().build();
        }
        service.delete(userId);
        return ResponseEntity.noContent().build();
    }
}
