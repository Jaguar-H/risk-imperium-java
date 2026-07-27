package com.risk.service;

import com.risk.model.Player;
import com.risk.model.User;
import com.risk.repository.Users;
import org.springframework.stereotype.Service;

@Service
public class PlayerService {
    private final Users users;

    public PlayerService(Users users) {
        this.users = users;
    }

    public Player create(String playerId, boolean isHost) {
        User user = users.get(playerId);
        return  new Player(playerId, user.getUsername(),isHost);
    }
}
