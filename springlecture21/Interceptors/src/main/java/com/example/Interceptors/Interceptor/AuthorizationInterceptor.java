package com.example.Interceptors.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

@Component
public class AuthorizationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws IOException {

        String userRole = request.getHeader("x-user-role");

        // Allow access only to ADMIN users
        if (userRole != null && userRole.equals("ADMIN")) {
            return true;
        }

        // Deny access to non-ADMIN users
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json");

        response.getWriter().write(
                "\n" +
                        "{\n" +
                        "    \"message\":\"you are not authorized to perform this activity\"\n" +
                        "}"
        );

        return false;
    }
}