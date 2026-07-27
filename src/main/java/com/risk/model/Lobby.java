package com.risk.model;

import com.risk.dto.LobbyDataDto;
import com.risk.dto.PlayerDetail;

import java.util.ArrayList;
import java.util.List;




public class Lobby {
    private final String id;
    private final RoomType roomType;
    private final Status status = Status.WAITING;
    private final List<Player> players = new ArrayList<Player>();

    public Lobby(String id, RoomType roomType) {
        this.id = id;
        this.roomType = roomType;
    }

    public void add(Player player) {
        players.add(player);
    }

    public boolean playerExists(String playerId) {
        for (Player player : players) {
            if(player.getId().equals(playerId)) return true;
        }
        return false;
    }

    public List<PlayerDetail> getPlayerDetails() {
        return  players.stream().map(Player::details).toList();
    }

    public boolean isHost(String playerId) {
        for (Player player : players) {
            if(player.getId().equals(playerId)){
                return  player.getIsHost();
            }
        }
        return  false;
    }

    public LobbyDataDto createDto(String playerId) {
        List<PlayerDetail> playerDetails = getPlayerDetails();
        boolean isHost = isHost(playerId);
        return  new LobbyDataDto(playerDetails,isHost,status,this);
    }
}
