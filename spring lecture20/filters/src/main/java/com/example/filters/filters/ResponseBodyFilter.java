package com.example.filters.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;

//@Component
public class ResponseBodyFilter implements Filter {


    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {



        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;

        // Convert ServletResponse into HttpServletResponse
        HttpServletResponse httpServletResponse =
                (HttpServletResponse) servletResponse;

        ContentCachingResponseWrapper wrapperedResponse = new ContentCachingResponseWrapper(httpServletResponse);

        filterChain.doFilter(servletRequest,wrapperedResponse);

        byte[] originalBodyByte = wrapperedResponse.getContentAsByteArray();

        String originalBody = new String(originalBodyByte);

        String modifiedBody = """
                {
                "originalResponse":%s,
                "appName" : "Student Management System"
                }
                
                """.formatted(originalBody);

        wrapperedResponse.resetBuffer();


        wrapperedResponse.getWriter().write(modifiedBody);

        wrapperedResponse.copyBodyToResponse();
    }


}

//
//"{
//        "name":"Aditya",
//        "message":"User is saved successfully"
//"appName":"Student Management Application "
//        }
//        "