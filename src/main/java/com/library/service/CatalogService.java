package com.library.service;

import com.library.model.Book;

import java.util.List;

/**
 * Handles everything related to managing the book catalog: adding,
 * removing, and searching books. Deliberately kept separate from
 * IssueService (Single Responsibility Principle) — catalog management
 * and issue/return workflows are different concerns that change for
 * different reasons.
 */
public interface CatalogService {

    Book addBook(String isbn, String title, String author);

    void removeBook(String bookId);

    Book getBook(String bookId);

    List<Book> getAllBooks();

    List<Book> searchByTitle(String title);
}
