package com.risk.service;

import com.risk.model.User;
import com.risk.repository.Users;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final Users users;
    private final IdGenerator idGenerator;

    public AuthService(Users users, IdGenerator idGenerator) {
        this.users = users;
        this.idGenerator = idGenerator;
    }

    public boolean isAuthenticated(HttpServletRequest request) {
        String playerId = getCookie(request, "playerId");
        if(playerId == null) return false;
        return users.containsKey(playerId);
    }

    private String getCookie(HttpServletRequest request, String cookieName) {
        Cookie[] cookies = request.getCookies();
        if(cookies==null) return null;
        for (Cookie cookie : cookies) {
            if (cookie.getName().equals(cookieName)) return cookie.getValue();
        }

        return null;
    }

    public String login(String username) {
        User user = new User(username);
        String id = idGenerator.generate();
        users.put(id, user);
        return id;
    }

    public String getPlayerId(HttpServletRequest request) {
       return getCookie(request, "playerId");
    }
}
