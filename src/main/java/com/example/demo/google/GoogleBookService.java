package com.example.demo.google;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GoogleBookService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String baseUrl;

    public GoogleBookService(
            @Value("${google.books.base-url:https://www.googleapis.com/books/v1}")
            String baseUrl) {
        this.baseUrl = baseUrl;
    }

    // Search books
    public GoogleBook searchBooks(String query, Integer maxResults, Integer startIndex) {

        String url = String.format(
                "%s/volumes?q=%s&maxResults=%d&startIndex=%d",
                baseUrl,
                query,
                maxResults == null ? 10 : maxResults,
                startIndex == null ? 0 : startIndex
        );

        return restTemplate.getForObject(url, GoogleBook.class);
    }

    // Get a single book
    public GoogleBook.Item getBookById(String googleId) {

        String url = String.format("%s/volumes/%s", baseUrl, googleId);

        return restTemplate.getForObject(url, GoogleBook.Item.class);

    }

}