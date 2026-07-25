package com.risk.controller;

import com.risk.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriBuilder;

import java.net.URI;

@RestController()
@RequestMapping("/api/auth")
public class AuthController {


    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username) {
        String playerId = authService.login(username);
        ResponseCookie cookie = ResponseCookie.from("playerId", playerId).httpOnly(true).secure(true).path("/").build();
        URI home = URI.create("/");
        return ResponseEntity.status(302).location(home).header(HttpHeaders.SET_COOKIE, cookie.toString()).build();
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        ResponseCookie cookie = ResponseCookie.from("playerId").secure(true).httpOnly(true).path("/").maxAge(0).build();
        URI loginPage = URI.create("/login.html");
        return ResponseEntity.status(302).location(loginPage).header(HttpHeaders.SET_COOKIE, cookie.toString()).build();
    }

}
