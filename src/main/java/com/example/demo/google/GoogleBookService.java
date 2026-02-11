package com.example.demo.google;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GoogleBookService {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public GoogleBookService(@Value("${google.books.base-url:https://www.googleapis.com/books/v1}") String baseUrl) {
        this.restTemplate = new RestTemplate();
        this.baseUrl = baseUrl;
    }

    // Search multiple books
    public GoogleBook searchBooks(String query, Integer maxResults, Integer startIndex) {
        return restTemplate.getForObject(
                baseUrl + "/volumes?q={query}&maxResults={max}&startIndex={start}",
                GoogleBook.class,
                query,
                maxResults != null ? maxResults : 10,
                startIndex != null ? startIndex : 0
        );
    }

    // Fetch a single book by Google ID
    public GoogleBook.Item getBookById(String googleId) {
        return restTemplate.getForObject(
                baseUrl + "/volumes/{id}",
                GoogleBook.Item.class,
                googleId
        );
    }
}
