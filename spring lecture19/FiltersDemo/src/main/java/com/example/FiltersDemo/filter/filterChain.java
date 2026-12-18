package com.example.FiltersDemo.filter;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;

public interface filterChain {

    public void doFilter(
            ServletRequest var1,
            ServletResponse var2)throws IOException,ServletException;


}
