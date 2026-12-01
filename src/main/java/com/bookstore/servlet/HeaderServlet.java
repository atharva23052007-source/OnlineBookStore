package com.bookstore.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/header")
public class HeaderServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        out.println("<h2>ONLINE BOOK STORE</h2>");

        if (session != null && session.getAttribute("username") != null) {
            out.println("<p>Welcome, " + session.getAttribute("username") + "</p>");
        }

        out.println("<hr>");
    }
}