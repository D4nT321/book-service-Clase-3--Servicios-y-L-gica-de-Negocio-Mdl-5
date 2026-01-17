package com.devsenior.dante.bookservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.dante.bookservice.model.Book;
import com.devsenior.dante.bookservice.service.BookService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/api/books")
public class BookController { //Servicio RESTful

    
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @GetMapping //GET/api/books
    public List<Book> getAllBooks() {
        return bookService.findAll();
    }

     @GetMapping("/{isbn}") //GET/api/books/123456
    public Book getByIsbn(@PathVariable String isbn) {
        return bookService.finById(isbn);
    }

    @PostMapping //POST/api/books -> Body
    public Book newBook(@RequestBody Book book) {
        return bookService.create(book);
    }

    @PutMapping("/{isbn}") //PUT/api/books/123456 -> Body
    public Book updateBook(@PathVariable String isbn, @RequestBody Book book) {
        return bookService.update(isbn, book);
    }

    @DeleteMapping("/{isbn}")
    public void deleteBook(@PathVariable String isbn) {
         bookService.delete(isbn);

    }

    

}
