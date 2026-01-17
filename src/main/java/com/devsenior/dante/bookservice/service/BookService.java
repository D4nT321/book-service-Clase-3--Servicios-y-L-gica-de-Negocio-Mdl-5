package com.devsenior.dante.bookservice.service;

import java.util.List;

import com.devsenior.dante.bookservice.model.Book;

public interface BookService {

    List<Book> findAll();

    Book finById(String id);

    Book create (Book info);

    Book update(String id, Book info);

    void delete(String id);


}
