package com.example.session08_1.controller;

import com.example.session08_1.dto.BookCreateDTO;
import com.example.session08_1.entity.Book;
import com.example.session08_1.service.BookService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.io.IOException;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Book createBook(@ModelAttribute BookCreateDTO dto)
            throws IOException {

        return bookService.createBook(dto);
    }
}