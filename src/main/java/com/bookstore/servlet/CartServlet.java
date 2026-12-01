package com.bookstore.servlet;

import com.bookstore.model.Book;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }

        String action = request.getParameter("action");
        String id = request.getParameter("id");

        if ("add".equals(action) && id != null) {
            int bookId = Integer.parseInt(id);
            cart.put(bookId, cart.getOrDefault(bookId, 0) + 1);
        }

        if ("remove".equals(action) && id != null) {
            cart.remove(Integer.parseInt(id));
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        List<Book> books = (List<Book>) getServletContext()
                .getAttribute("books");

        double total = 0;

        out.println("<html><body>");
        out.println("<h1>Your Shopping Cart</h1>");
        out.println("<a href='catalog'>Continue Shopping</a> | ");
        out.println("<a href='logout'>Logout</a><hr>");

        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>Book</th><th>Price</th><th>Quantity</th><th>Subtotal</th><th>Action</th></tr>");

        for (Book book : books) {
            int quantity = cart.getOrDefault(book.getId(), 0);

            if (quantity > 0) {
                double subtotal = book.getPrice() * quantity;
                total += subtotal;

                out.println("<tr>");
                out.println("<td>" + book.getTitle() + "</td>");
                out.println("<td>₹" + book.getPrice() + "</td>");
                out.println("<td>" + quantity + "</td>");
                out.println("<td>₹" + subtotal + "</td>");
                out.println("<td><a href='cart?action=remove&id=" + book.getId() + "'>Remove</a></td>");
                out.println("</tr>");
            }
        }

        out.println("</table>");
        out.println("<h3>Total: ₹" + total + "</h3>");
        out.println("<a href='checkout'>Proceed to Checkout</a>");
        out.println("</body></html>");
    }
}