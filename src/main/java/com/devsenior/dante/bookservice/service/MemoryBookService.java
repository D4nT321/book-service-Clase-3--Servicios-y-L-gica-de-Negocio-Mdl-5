package com.devsenior.dante.bookservice.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.dante.bookservice.model.Book;

@Service
public class MemoryBookService implements BookService {

    private List<Book> books = new ArrayList<>();



    @Override
    public List<Book> findAll() {
       return books;

    }

    @Override
    public Book finById(String id) {
    //for (Book book : books) {
    //   if(book.getIsbn().equals(id)) {
    //        return book;
    //    }
    //}
    // return null;

        return books.stream()
        .filter(b -> b.getIsbn().equalsIgnoreCase(id))
        .peek(System.out::println)
        .findFirst()
        .orElse(null);
    }

    @Override
    public Book create(Book info) {
      books.add(info);
      return info;
    }

    @Override
    public Book update(String id, Book info) {
       var book = finById(id);
       if(book != null) {
        book.setIsbn(info.getIsbn());
        book.setTitulo(info.getTitulo());
        book.setAutor(info.getAutor());

       }
       return book; 
      
    }

    @Override
    public void delete(String id) {
       //var book = finById(id);
       //books.remove(book);
       books = books.stream()
       .filter(b -> !b.getIsbn().equalsIgnoreCase(id))
       .toList();

    }
    

}
