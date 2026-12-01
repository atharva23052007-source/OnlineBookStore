package com.bookstore.servlet;

import com.bookstore.model.Book;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        List<Book> books = (List<Book>) getServletContext()
                .getAttribute("books");

        double total = 0;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Order Confirmation</h1>");

        if (cart == null || cart.isEmpty()) {
            out.println("<h3>Your cart is empty!</h3>");
        } else {
            out.println("<h3>Thank you for your order!</h3>");
            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr><th>Book</th><th>Quantity</th><th>Subtotal</th></tr>");

            for (Book book : books) {
                int quantity = cart.getOrDefault(book.getId(), 0);

                if (quantity > 0) {
                    double subtotal = book.getPrice() * quantity;
                    total += subtotal;

                    out.println("<tr>");
                    out.println("<td>" + book.getTitle() + "</td>");
                    out.println("<td>" + quantity + "</td>");
                    out.println("<td>₹" + subtotal + "</td>");
                    out.println("</tr>");
                }
            }

            out.println("</table>");
            out.println("<h3>Grand Total: ₹" + total + "</h3>");

            cart.clear();
        }

        out.println("<a href='catalog'>Back to Catalog</a>");
        out.println("</body></html>");
    }
}