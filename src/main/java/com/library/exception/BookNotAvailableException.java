package com.library.exception;

/**
 * Thrown when an attempt is made to issue a book that is already issued
 * to someone else. This is the core "prevent issuing unavailable books"
 * rule from the requirements, enforced as a first-class exception rather
 * than a silent boolean return so callers can't accidentally ignore it.
 */
public class BookNotAvailableException extends RuntimeException {
    public BookNotAvailableException(String bookId) {
        super("Book with id " + bookId + " is not available for issue");
    }
}
