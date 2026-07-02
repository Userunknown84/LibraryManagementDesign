package com.library.model;

import java.time.LocalDateTime;

/**
 * Represents a single issue/return transaction, linking a book to a member
 * with timestamps. Kept separate from Book and Member so that transaction
 * history can grow independently of the entities it references
 * (Single Responsibility Principle).
 */
public class IssueRecord {

    private final String bookId;
    private final String memberId;
    private final LocalDateTime issuedAt;
    private LocalDateTime returnedAt;

    public IssueRecord(String bookId, String memberId, LocalDateTime issuedAt) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issuedAt = issuedAt;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    public LocalDateTime getReturnedAt() {
        return returnedAt;
    }

    public boolean isReturned() {
        return returnedAt != null;
    }

    public void markReturned(LocalDateTime returnedAt) {
        this.returnedAt = returnedAt;
    }

    @Override
    public String toString() {
        return String.format("IssueRecord{bookId='%s', memberId='%s', issuedAt=%s, returnedAt=%s}",
                bookId, memberId, issuedAt, returnedAt);
    }
}
