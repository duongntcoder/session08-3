package com.example.session08_1.controller;

import com.example.session08_1.dto.BookCreateDTO;
import com.example.session08_1.entity.Book;
import com.example.session08_1.service.BookService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.example.session08_1.dto.BookUpdateStockDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
    @PatchMapping("/update/{id}")
    public Book updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto) {

        return bookService.updateBook(id, dto);
    }
    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id){

        return bookService.getBookById(id);
    }
}