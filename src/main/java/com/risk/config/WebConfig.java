package com.risk.config;

import com.risk.interceptor.AuthInterceptor;
import com.risk.interceptor.LobbyInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final AuthInterceptor authInterceptor;
    private final LobbyInterceptor lobbyInterceptor;

    public WebConfig(AuthInterceptor authInterceptor, LobbyInterceptor lobbyInterceptor) {
        this.authInterceptor = authInterceptor;
        this.lobbyInterceptor = lobbyInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor).excludePathPatterns("/login.html", "/api/auth/login", "/assets/**", "/styles/**", "/scripts/**");
        registry.addInterceptor(lobbyInterceptor).addPathPatterns("/api/lobbies/").includeHttpMethods(HttpMethod.GET);

    }
}