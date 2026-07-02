package com.library.model;

import com.library.enums.BookStatus;

import java.util.Objects;

/**
 * Represents a single physical copy of a book in the library catalog.
 *
 * Design note: We model each Book as an individual, trackable copy (rather than
 * a shared catalog entry) so that a library holding multiple copies of the same
 * ISBN can issue/return each copy independently and report accurate availability.
 */
public class Book {

    private final String id;
    private final String isbn;
    private final String title;
    private final String author;
    private BookStatus status;

    public Book(String id, String isbn, String title, String author) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.status = BookStatus.AVAILABLE;
    }

    public String getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void markIssued() {
        this.status = BookStatus.ISSUED;
    }

    public void markAvailable() {
        this.status = BookStatus.AVAILABLE;
    }

    public boolean isAvailable() {
        return this.status == BookStatus.AVAILABLE;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return id.equals(book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Book{id='%s', isbn='%s', title='%s', author='%s', status=%s}",
                id, isbn, title, author, status);
    }
}
