package com.risk.service;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    public boolean isAuthenticated(HttpServletRequest request) {
        return false;
    }
}
