package com.library.service.impl;

import com.library.exception.BookNotFoundException;
import com.library.model.Book;
import com.library.repository.BookRepository;
import com.library.service.CatalogService;

import java.util.List;
import java.util.UUID;

/**
 * Default implementation of CatalogService. Depends only on the
 * BookRepository abstraction, not a concrete storage class, so the
 * persistence mechanism can change without any change here
 * (Dependency Inversion Principle).
 */
public class CatalogServiceImpl implements CatalogService {

    private final BookRepository bookRepository;

    public CatalogServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book addBook(String isbn, String title, String author) {
        String id = UUID.randomUUID().toString();
        Book book = new Book(id, isbn, title, author);
        bookRepository.save(book);
        return book;
    }

    @Override
    public void removeBook(String bookId) {
        getBook(bookId); // ensures it exists, throws BookNotFoundException otherwise
        bookRepository.deleteById(bookId);
    }

    @Override
    public Book getBook(String bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitle(title);
    }
}
