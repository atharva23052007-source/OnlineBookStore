package com.bookstore.servlet;

import com.bookstore.model.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/catalog")
public class CatalogServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        List<Book> books = (List<Book>) getServletContext()
                .getAttribute("books");

        String username = (String) request.getSession()
                .getAttribute("username");

        out.println("<html><head><title>Book Catalog</title></head><body>");
        out.println("<h1>Online Book Store</h1>");
        out.println("<h3>Welcome, " + username + "</h3>");
        out.println("<a href='cart'>View Cart</a> | ");
        out.println("<a href='logout'>Logout</a>");
        out.println("<hr><h2>Available Books</h2>");

        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>ID</th><th>Title</th><th>Author</th><th>Price</th><th>Action</th></tr>");

        for (Book book : books) {
            out.println("<tr>");
            out.println("<td>" + book.getId() + "</td>");
            out.println("<td>" + book.getTitle() + "</td>");
            out.println("<td>" + book.getAuthor() + "</td>");
            out.println("<td>₹" + book.getPrice() + "</td>");
            out.println("<td><a href='cart?action=add&id=" + book.getId() + "'>Add to Cart</a></td>");
            out.println("</tr>");
        }

        out.println("</table></body></html>");
    }
}