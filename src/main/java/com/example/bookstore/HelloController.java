package com.example.bookstore;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring!";
    }

    @GetMapping("/book")
    public Book getBook() {
        return new Book(1, "Java Basics", 499.0);
    }

    @GetMapping("/books")
    public List<Book> getBooks() {
        List<Book> books = new ArrayList<>();          // khali register

        books.add(new Book(1, "Java Basics", 499.0));  // books jodo
        books.add(new Book(2, "Spring Guide", 699.0));
        books.add(new Book(3, "SQL Handbook", 399.0));

        return books;                                  // poori list return

    }
}