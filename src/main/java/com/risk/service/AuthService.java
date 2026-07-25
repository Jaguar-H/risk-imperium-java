package com.risk.service;

import com.risk.model.User;
import com.risk.model.Users;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {

    private final Users users;

    public AuthService(Users users) {
        this.users = users;
    }

    public boolean isAuthenticated(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) return false;
        for (Cookie cookie : cookies) {
            if (cookie.getName().equals("playerId")) return users.containsKey(cookie.getValue());
        }

        return false;
    }

    public String login(String username) {
        User user = new User(username);
        String uuid = UUID.randomUUID().toString();
        users.put(uuid, user);
        return uuid;
    }
}
