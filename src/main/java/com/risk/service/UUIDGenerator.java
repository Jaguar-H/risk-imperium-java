package com.risk.service;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UUIDGenerator implements IdGenerator {
    private Integer lobbyId = 100;

    @Override
    public String generate() {
        return UUID.randomUUID().toString();
    }

    @Override
    public String generateLobbyId() {
        return String.valueOf(lobbyId++);
    }
}