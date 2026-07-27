package com.risk.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public final class User {
    private final String username;
    private String lobbyId = null;
    private String gameId = null;

    public User(String username) {
        this.username = username;
    }

}
