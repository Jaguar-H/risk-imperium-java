package com.risk.model;

import com.risk.dto.LobbyDataDto;
import com.risk.dto.PlayerDetail;
import java.util.ArrayList;
import java.util.List;

public class Lobby {
    private final String id;
    private final RoomType roomType;
    public Status status = Status.WAITING;
    private final List<Player> players = new ArrayList<>();

    public Lobby(String id, RoomType roomType) {
        this.id = id;
        this.roomType = roomType;
    }

    public void add(Player player) {
        players.add(player);
        if (roomType.equals(RoomType.PRIVATE) && players.size() > 2) status = Status.READY;
        if (roomType.equals(RoomType.PUBLIC) && players.size() == 6) status = Status.IN_GAME;
    }

    public boolean playerExists(String playerId) {
        for (Player player : players) {
            if (player.getId().equals(playerId)) return true;
        }
        return false;
    }

    public List<PlayerDetail> getPlayerDetails() {
        return players.stream().map(Player::details).toList();
    }

    public boolean isHost(String playerId) {
        for (Player player : players) {
            if (player.getId().equals(playerId)) {
                return player.getIsHost();
            }
        }
        return false;
    }

    public LobbyDataDto createDto(String playerId) {
        List<PlayerDetail> playerDetails = getPlayerDetails();
        boolean isHost = isHost(playerId);
        return new LobbyDataDto(playerDetails, isHost, status, id);
    }

    public boolean remove(String playerId) {
        boolean isHost = isHost(playerId);
        boolean removed = players.removeIf(player -> player.getId().equals(playerId));
        if (isHost && !players.isEmpty()) {
            players.getFirst().assignHost();
        }

        if(players.size() < 3) status = Status.WAITING;

        if (players.isEmpty()) status = Status.DELETED;
        return removed;
    }

    public boolean canJoin() {
        return roomType.equals(RoomType.PUBLIC) && players.size() < 6 && status.equals(Status.WAITING);
    }
}
