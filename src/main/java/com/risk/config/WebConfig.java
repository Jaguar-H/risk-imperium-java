package com.risk.config;

import com.risk.interceptor.AuthInterceptor;
import com.risk.interceptor.LobbyInterceptor;
import com.risk.interceptor.Redirector;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final AuthInterceptor authInterceptor;
    private final LobbyInterceptor lobbyInterceptor;
    private final HandlerInterceptor gameInterceptor;
    private final Redirector redirector;

    public WebConfig(AuthInterceptor authInterceptor, LobbyInterceptor lobbyInterceptor, HandlerInterceptor gameInterceptor, Redirector redirector) {
        this.authInterceptor = authInterceptor;
        this.lobbyInterceptor = lobbyInterceptor;
        this.gameInterceptor = gameInterceptor;
        this.redirector = redirector;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor).excludePathPatterns("/login.html", "/api/auth/login", "/assets/**", "/styles/**", "/scripts/**");
        registry.addInterceptor(redirector).addPathPatterns("/login.html","/", "/lobby.html", "/game.html");
//        registry.addInterceptor(lobbyInterceptor).addPathPatterns( "/api/lobbies/", "/api/lobbies/leave", "/api/lobbies/start").includeHttpMethods(HttpMethod.GET);
        registry.addInterceptor(lobbyInterceptor).addPathPatterns("/api/lobbies/").includeHttpMethods(HttpMethod.GET);
        registry.addInterceptor(lobbyInterceptor).addPathPatterns("/api/lobbies/leave").includeHttpMethods(HttpMethod.POST);
        registry.addInterceptor(gameInterceptor).addPathPatterns("/api/game/**");
    }
}