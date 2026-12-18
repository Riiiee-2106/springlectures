package com.example.FiltersDemo.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@Order(2)
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest servletRequest,
            ServletResponse servletResponse,
            FilterChain filterChain
    ) throws IOException, ServletException {

        long startTime = System.currentTimeMillis();

        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;

        String requestId = UUID.randomUUID().toString();

        httpResponse.setHeader("X-Request-ID", requestId);

        // Executed before request reaches the controller
        System.out.println("Request entered in logging filter:Incoming request " + httpRequest.getMethod() + " " + httpRequest.getRequestURI());

        // Pass request and response to the next filter or servlet
        try {
            filterChain.doFilter(servletRequest, servletResponse);
        } finally {


            long duration = System.currentTimeMillis() - startTime;

            System.out.println("Response status: " + httpResponse.getStatus());

            System.out.println("API Response time: " + duration);


            // Executed after downstream processing returns
            System.out.println("Response returned through logging filter:Outgoing Response" + httpResponse.getStatus());
        }
    }
}
