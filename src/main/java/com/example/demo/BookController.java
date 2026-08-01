package com.example.demo;

import com.example.demo.db.Book;
import com.example.demo.db.BookRepository;
import com.example.demo.google.GoogleBook;
import com.example.demo.google.GoogleBookService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
public class BookController {
    private final BookRepository bookRepository;
    private final GoogleBookService googleBookService;

    @Autowired
    public BookController(BookRepository bookRepository, GoogleBookService googleBookService) {
        this.bookRepository = bookRepository;
        this.googleBookService = googleBookService;
    }

    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    @PostMapping("/books/{googleId}")
    public ResponseEntity<Book> addBookByGoogleId(@PathVariable String googleId) {
        try {
            GoogleBook.Item googleItem = googleBookService.getBookById(googleId);

            if (googleItem == null || googleItem.volumeInfo() == null) {
                return ResponseEntity.badRequest().build();
            }
            
            String title = googleItem.volumeInfo().title();
            String author = (googleItem.volumeInfo().authors() != null && !googleItem.volumeInfo().authors().isEmpty())
                    ? googleItem.volumeInfo().authors().get(0)
                    : "Unknown";
            Integer pageCount = googleItem.volumeInfo().pageCount();

            Book book = new Book(googleId, title, author, pageCount);

            bookRepository.save(book);

            return ResponseEntity.status(201).body(book);

        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
