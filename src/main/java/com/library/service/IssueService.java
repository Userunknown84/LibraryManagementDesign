package com.library.service;

import com.library.model.IssueRecord;

import java.util.List;

/**
 * Handles the core issue/return workflow: issuing a book to a member,
 * returning it, and enforcing availability rules. This is the one place
 * in the system where the "prevent issuing unavailable books" rule is
 * enforced, keeping that responsibility isolated from catalog and
 * member management (Single Responsibility Principle).
 */
public interface IssueService {

    IssueRecord issueBook(String bookId, String memberId);

    IssueRecord returnBook(String bookId, String memberId);

    List<IssueRecord> getIssueHistory();
}
