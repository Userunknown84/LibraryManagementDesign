package com.library.exception;

/**
 * Thrown when a return is attempted for a book that was not actually
 * issued to the given member (e.g. wrong member, already returned).
 */
public class InvalidReturnException extends RuntimeException {
    public InvalidReturnException(String bookId, String memberId) {
        super("Book with id " + bookId + " is not currently issued to member " + memberId);
    }
}
