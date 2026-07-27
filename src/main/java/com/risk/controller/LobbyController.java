package com.risk.controller;

import com.risk.dto.CreateRoomDto;
import com.risk.dto.ErrorResponse;
import com.risk.dto.LobbyDataDto;
import com.risk.execprtion.LobbyNotFoundException;
import com.risk.model.Player;
import com.risk.model.RoomType;
import com.risk.model.User;
import com.risk.repository.Users;
import com.risk.service.AuthService;
import com.risk.service.LobbyService;
import com.risk.service.PlayerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/lobbies")
public class LobbyController {

    private final LobbyService lobbyService;
    private final AuthService authService;
    private final PlayerService playerService;
    private final Users users;

    public LobbyController(LobbyService lobbyService, AuthService authService, PlayerService playerService, Users users) {
        this.lobbyService = lobbyService;
        this.authService = authService;
        this.playerService = playerService;
        this.users = users;
    }

    @PostMapping("/")
    public ResponseEntity<?> createRoom(@RequestBody CreateRoomDto createLobbyDto, HttpServletRequest request) {
        RoomType roomType = createLobbyDto.type();
        String lobbyId = lobbyService.create(roomType);
        String playerId = authService.getPlayerId(request);
        Player player = playerService.create(playerId,true);

        try {
            lobbyService.add(lobbyId, player);
        } catch (LobbyNotFoundException e) {
            ErrorResponse errorResponse = new ErrorResponse(e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }

        User user = users.get(playerId);
        user.setLobbyId(lobbyId);
        URI lobby = URI.create("/lobby.html");
        return ResponseEntity.status(302).location(lobby).build();
    }

    @PostMapping("/{lobbyId}/join")
    public ResponseEntity<?> joinLobby(@PathVariable String lobbyId, HttpServletRequest request) {
        String playerId = authService.getPlayerId(request);
        Player player = playerService.create(playerId,false);
        try {
            lobbyService.add(lobbyId, player);
        } catch (LobbyNotFoundException e) {
            ErrorResponse errorResponse = new ErrorResponse(e.getMessage());
            return ResponseEntity.status(404).body(errorResponse);
        }
        User user = users.get(playerId);
        user.setLobbyId(lobbyId);
        URI lobby = URI.create("/lobby.html");
        return ResponseEntity.status(302).location(lobby).build();
    }

    @GetMapping("/")
    public ResponseEntity<LobbyDataDto> getLobbyData(HttpServletRequest request) {
        String playerId = authService.getPlayerId(request);
        User user = users.get(playerId);
        String lobbyId = user.getLobbyId();
        LobbyDataDto data = lobbyService.getData(lobbyId, playerId);
        return  ResponseEntity.ok(data);

    }
}
