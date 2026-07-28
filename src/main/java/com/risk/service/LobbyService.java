package com.risk.service;

import com.risk.dto.LobbyDataDto;
import com.risk.execprtion.LobbyNotFoundException;
import com.risk.model.Lobby;
import com.risk.model.Player;
import com.risk.model.RoomType;
import com.risk.model.Status;
import com.risk.repository.Lobbies;
import org.springframework.stereotype.Service;

import java.util.Map;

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
        if (lobby == null || lobby.status.equals(Status.DELETED) || lobby.status.equals(Status.IN_GAME))
            throw new LobbyNotFoundException("Lobby with id %s not found".formatted(lobbyId));
        lobby.add(player);
    }

    public LobbyDataDto getData(String lobbyId, String playerId) {
        Lobby lobby = lobbies.get(lobbyId);
        return lobby.createDto(playerId);
    }

    public boolean remove(String lobbyId, String playerId) {
        Lobby lobby = lobbies.get(lobbyId);
        if(lobby.status.equals(Status.IN_GAME)) return false;
        return lobby.remove(playerId);
    }

    public String joinOrCreateLobby(RoomType roomType) {
        if(roomType.equals(RoomType.PRIVATE)) return create(roomType);
        String lobbyId = findAvailablePublicRoom();
        if(lobbyId == null){
            return create(roomType);
        }
        return lobbyId;
    }

    private String findAvailablePublicRoom() {
        for (Map.Entry<String, Lobby> lobbyEntry : lobbies.entrySet()) {
            if(lobbyEntry.getValue().canJoin()) return lobbyEntry.getKey();
        }
        return null;
    }

    public boolean isActiveLobby(String lobbyId) {

        return  lobbies.containsKey(lobbyId);
    }
}
