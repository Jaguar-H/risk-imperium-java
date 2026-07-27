package com.risk.service;

import com.risk.dto.LobbyDataDto;
import com.risk.execprtion.LobbyNotFoundException;
import com.risk.model.Lobby;
import com.risk.model.Player;
import com.risk.model.RoomType;
import com.risk.repository.Lobbies;
import org.springframework.stereotype.Service;

@Service
public class LobbyService {
    private final IdGenerator idGenerator;
    private final Lobbies lobbies;

    public LobbyService(IdGenerator idGenerator, Lobbies lobbies) {
        this.idGenerator = idGenerator;
        this.lobbies = lobbies;
    }

    public String create(RoomType roomType) {
        String id = idGenerator.generateLobbyId();
        Lobby lobby = new Lobby(id, roomType);
        lobbies.put(id, lobby);
        return id;
    }

    public void add(String lobbyId, Player player) throws LobbyNotFoundException {
        Lobby lobby = lobbies.get(lobbyId);
        if (lobby == null) throw new LobbyNotFoundException("Lobby with id %s not found".formatted(lobbyId));
        lobby.add(player);
    }

    public LobbyDataDto getData(String lobbyId, String playerId) {
        Lobby lobby = lobbies.get(lobbyId);
        return lobby.createDto(playerId);
    }

}
