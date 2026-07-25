package com.risk.interceptor;

import com.risk.service.AuthService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    private final AuthService authService;

    public AuthInterceptor(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!authService.isAuthenticated(request)) {
            System.out.println("inside not auth");
            System.out.println(request.getRequestURL());
            response.sendRedirect("/login.html");
            return false;
        }
        System.out.println("here");
        return true;
    }
}
