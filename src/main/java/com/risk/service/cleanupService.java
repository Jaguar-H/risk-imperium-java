package com.risk.service;

import com.risk.model.Status;
import com.risk.repository.Lobbies;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.beans.ConstructorProperties;

@Service
@RequiredArgsConstructor
public class cleanupService {
    private final Lobbies lobbies;

    @Scheduled(fixedDelay = 10000)
    public void cleanupLobbies(){
        lobbies.forEach((id, lobby) -> {
            if(lobby.status.equals(Status.DELETED)) lobbies.remove(id);
        });
    }
}
