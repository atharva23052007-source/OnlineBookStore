package com.bookstore.listener;

import com.bookstore.model.Book;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.util.ArrayList;
import java.util.List;

@WebListener
public class AppListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        List<Book> books = new ArrayList<>();

        books.add(new Book(1, "Java Programming", "James Gosling", 450));
        books.add(new Book(2, "Python Basics", "Guido van Rossum", 350));
        books.add(new Book(3, "Web Development", "Jon Duckett", 550));

        event.getServletContext().setAttribute("books", books);

        System.out.println("Online Book Store Started Successfully!");
    }
}