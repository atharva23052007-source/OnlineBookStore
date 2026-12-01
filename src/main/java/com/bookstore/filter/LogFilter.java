package com.bookstore.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class LogFilter implements Filter {

    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        long startTime = System.currentTimeMillis();

        chain.doFilter(request, response);

        long endTime = System.currentTimeMillis();

        ServletContext context = request.getServletContext();

        Integer visits = (Integer) context.getAttribute("visitCount");

        if (visits == null) {
            visits = 0;
        }

        context.setAttribute("visitCount", visits + 1);

        System.out.println("Method: " + req.getMethod());
        System.out.println("Request URI: " + req.getRequestURI());
        System.out.println("Processing Time: " + (endTime - startTime) + " ms");
        System.out.println("Total Visits: " + (visits + 1));
    }
}