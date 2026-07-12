package com.example.session08_1.service;

import com.example.session08_1.dto.BookCreateDTO;
import com.example.session08_1.entity.Book;
import com.example.session08_1.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.example.session08_1.dto.BookUpdateStockDTO;
import com.example.session08_1.exception.ResourceNotFoundException;
import java.io.File;
import java.io.IOException;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book createBook(BookCreateDTO dto) throws IOException {

        File folder = new File("uploads");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String fileName = dto.getCoverImage().getOriginalFilename();

        dto.getCoverImage().transferTo(new File(folder, fileName));

        Book book = new Book();

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(fileName);

        return bookRepository.save(book);
    }
    public Book updateBook(Long id, BookUpdateStockDTO dto) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found"));

        book.setStock(dto.getStock());

        return bookRepository.save(book);
    }
    public Book getBookById(Long id){

        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found"));
    }
}