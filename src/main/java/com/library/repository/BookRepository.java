package com.library.repository;

import com.library.model.Book;

import java.util.List;
import java.util.Optional;

/**
 * Abstraction over book storage. Depending on this interface (rather than a
 * concrete storage class) lets the service layer stay agnostic of how/where
 * books are persisted (Dependency Inversion Principle) — an in-memory
 * implementation can later be swapped for a database-backed one without
 * touching any business logic.
 */
public interface BookRepository {

    void save(Book book);

    Optional<Book> findById(String bookId);

    List<Book> findAll();

    List<Book> findByTitle(String title);

    void deleteById(String bookId);
}
