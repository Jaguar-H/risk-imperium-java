package com.risk.controller;

import com.risk.service.AuthService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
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
    public ResponseEntity<?> login(@RequestParam String username){
        String playerId = authService.login(username);
        ResponseCookie cookie = ResponseCookie.from("playerId", playerId).httpOnly(true).secure(true).path("/").build();
        URI home = URI.create("/");
        return  ResponseEntity.status(302).location(home).header(HttpHeaders.SET_COOKIE, cookie.toString()).build();
    }
}
