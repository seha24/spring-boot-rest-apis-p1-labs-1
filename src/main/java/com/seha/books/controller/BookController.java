package com.seha.books.controller;

import com.seha.books.entity.Book;
import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookController {

    private List<Book> books = new ArrayList<>();

    public BookController() {
        initialiseBooks();
    }

    private void initialiseBooks(){
        books.addAll(List.of(
                new Book("title one","author one","science"),
                new Book("title two","author two","science"),
                new Book("title three","author three","history"),
                new Book("title four","author four","math"),
                new Book("title five","author five","math"),
                new Book("title six","author six","math")
        ));
    }

    @GetMapping(path = "/api/books")
    public List<Book> getBooks(@RequestParam(required = false) String category){
/*
        if(category == null){
            return books;
        }

        return books.stream()
                .filter(book -> book.getCategory().equalsIgnoreCase(category))
                .toList();
*/
        return  category == null ? books : books.stream()
                                           .filter(book -> book.getCategory().equalsIgnoreCase(category))
                                           .toList();
    }


    @GetMapping("/api/books/{title}")
    public Book getBookByTitle(@PathVariable String title){
        return books.stream()
                .filter(book -> book.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }



}
