package com.example.bookstore;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private List<Book> books = new ArrayList<>();
    public HelloController() {
        books.add(new Book(1, "Java Basics", 499.0));
        books.add(new Book(2, "Spring Guide", 699.0));
        books.add(new Book(3, "SQL Handbook", 399.0));
    }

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
        return books;
    }
    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id) {


        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);

            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }
}