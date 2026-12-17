package com.chisumo.SpringBootApplicationDemo.Filters;

import jakarta.servlet.*;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest servletRequest,
            ServletResponse servletResponse,
            FilterChain filterChain) throws IOException, ServletException {
            //convert servletRequest to HttpServletRequest
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;

        System.out.println("Request URL: " + httpServletRequest.getRequestURI());

        filterChain.doFilter(servletRequest, servletResponse);
    }
}
