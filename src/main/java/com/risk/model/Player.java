package com.risk.model;

import com.risk.dto.PlayerDetail;
import com.risk.repository.Avatars;
import lombok.Getter;

@Getter
public final class Player {
    private final String id;
    private final String username;
    private Boolean isHost;
    private final Avatar avatar;

    private final boolean hasLeft = false;

    public Player(String id, String username,Boolean isHost) {
        this.id = id;
        this.username = username;
        this.isHost = isHost;
        this.avatar = Avatars.get();
    }

    public PlayerDetail details() {
        return new PlayerDetail(username, id, avatar, isHost);
    }

    public void assignHost() {
        isHost = true;
    }
}
