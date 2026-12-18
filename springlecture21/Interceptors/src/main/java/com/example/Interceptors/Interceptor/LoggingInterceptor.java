package com.example.Interceptors.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        System.out.println("Incoming request -------------");

        System.out.println("HTTP Method: " + request.getMethod());
        System.out.println("Request URI: " + request.getRequestURI());
        System.out.println("RequestParameter: " + request.getQueryString());
        System.out.println("Client IP: " + request.getRemoteAddr());

        // Avoid printing sensitive token values in logs
        System.out.println("Token Header Present: " +
                (request.getHeader("token") != null));

        if (handler instanceof HandlerMethod handlerMethod) {

            String controllerName = handlerMethod.getBeanType().getName();
            String methodName = handlerMethod.getMethod().getName();

            System.out.println("pre handle called");
            System.out.println("Controller name " + controllerName);
            System.out.println("method name " + methodName);
        }

        return true;
    }

    // @Override
    // public void postHandle(HttpServletRequest request,
    //                        HttpServletResponse response,
    //                        Object handler,
    //                        ModelAndView modelAndView) {
    //
    //     System.out.println("post handle called");
    //
    // }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) throws Exception {

        System.out.println("after completion");

        System.out.println("Request status: " + response.getStatus());

        // if (ex != null) {
        //     System.out.println(ex.getMessage());
        // } else {
        //
        // }

    }
}