package com.risk.dto;

import com.risk.model.Lobby;
import com.risk.model.Status;

import java.util.List;

public record LobbyDataDto(List<PlayerDetail> playerDetails, boolean isHost, Status lobbyState, Lobby data) {
}
