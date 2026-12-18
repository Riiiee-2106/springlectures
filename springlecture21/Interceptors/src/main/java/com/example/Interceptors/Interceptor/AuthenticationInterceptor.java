package com.example.Interceptors.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthenticationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        String apiKey = request.getHeader("x-api-key");

        // Allow request if API key is valid
        if (apiKey != null && apiKey.equals("secret123")) {
            return true;
        }

        // Reject request if API key is invalid or missing
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        return false;
    }
}