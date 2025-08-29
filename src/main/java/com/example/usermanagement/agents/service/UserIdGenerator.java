package com.example.usermanagement.agents.service;

import com.example.usermanagement.agents.repository.AgentRepository;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class UserIdGenerator {
    private static final String L = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final String D = "123456789";
    private final SecureRandom rnd = new SecureRandom();
    private final AgentRepository repo;

    public UserIdGenerator(AgentRepository repo) {
        this.repo = repo;
    }

    public String generate() {
        String id;
        do {
            StringBuilder sb = new StringBuilder(7);
            sb.append(L.charAt(rnd.nextInt(L.length())));
            sb.append(L.charAt(rnd.nextInt(L.length())));
            for (int i = 0; i < 5; i++) sb.append(D.charAt(rnd.nextInt(D.length())));
            id = sb.toString();
        } while (repo.existsById(id));
        return id;
    }
}
