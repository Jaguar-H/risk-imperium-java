package com.risk.interceptor;

import com.risk.model.Lobby;
import com.risk.model.User;
import com.risk.repository.Lobbies;
import com.risk.repository.Users;
import com.risk.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LobbyInterceptor implements HandlerInterceptor {

    private final AuthService authService;
    private final Users users;
    private final Lobbies lobbies;

    public LobbyInterceptor(AuthService authService, Users users, Lobbies lobbies) {
        this.authService = authService;
        this.users = users;
        this.lobbies = lobbies;
    }

    @Override
    public boolean preHandle(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler) throws Exception {
        String playerId = authService.getPlayerId(request);
        User user = users.get(playerId);
        String lobbyId = user.getLobbyId();
        if(lobbyId == null) {
            response.sendRedirect("/");
            return false;
        }
        Lobby lobby = lobbies.get(lobbyId);
        return lobby != null && lobby.playerExists(playerId);
    }
}
