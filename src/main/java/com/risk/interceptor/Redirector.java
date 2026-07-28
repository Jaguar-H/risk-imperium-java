package com.risk.interceptor;

import com.risk.model.User;
import com.risk.repository.Users;
import com.risk.service.AuthService;
import com.risk.service.LobbyService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class Redirector implements HandlerInterceptor {
    private final LobbyService lobbyService;
    private final AuthService authService;
    private final Users users;

    public Redirector(LobbyService lobbyService, AuthService authService, Users users) {
        this.lobbyService = lobbyService;
        this.authService = authService;
        this.users = users;
    }

    private String resolveLocation(User user) {
        if(user == null) return "/login.html";
        String lobbyId = user.getLobbyId();
        if(lobbyId != null && lobbyService.isActiveLobby(lobbyId)) return "/lobby.html";
        return "/";
    }

    public boolean preHandle(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler) throws Exception {
        String playerId = authService.getPlayerId(request);
        String path = request.getRequestURI();
        User user = users.get(playerId);
        String destination = resolveLocation(user);
        if(path.equals(destination)) return true;
        response.sendRedirect(destination);
        return false;
    }

}
