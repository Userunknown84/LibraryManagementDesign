package com.library.service.impl;

import com.library.exception.BookNotAvailableException;
import com.library.exception.BookNotFoundException;
import com.library.exception.InvalidReturnException;
import com.library.exception.MemberNotFoundException;
import com.library.model.Book;
import com.library.model.IssueRecord;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.service.IssueService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Default implementation of IssueService.
 *
 * Depends on BookRepository and MemberRepository directly (rather than on
 * CatalogService/MemberService) because issuing/returning is a transactional
 * operation across two entities — keeping it at the repository level avoids
 * routing state changes through unrelated service-layer concerns.
 */
public class IssueServiceImpl implements IssueService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final List<IssueRecord> issueHistory = new ArrayList<>();

    public IssueServiceImpl(BookRepository bookRepository, MemberRepository memberRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    @Override
    public IssueRecord issueBook(String bookId, String memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException(memberId));

        if (!book.isAvailable()) {
            // Core rule from the requirements: never issue an already-issued book.
            throw new BookNotAvailableException(bookId);
        }

        book.markIssued();
        member.addIssuedBook(bookId);
        bookRepository.save(book);
        memberRepository.save(member);

        IssueRecord record = new IssueRecord(bookId, memberId, LocalDateTime.now());
        issueHistory.add(record);
        return record;
    }

    @Override
    public IssueRecord returnBook(String bookId, String memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException(memberId));

        if (!member.hasIssuedBook(bookId)) {
            throw new InvalidReturnException(bookId, memberId);
        }

        book.markAvailable();
        member.removeIssuedBook(bookId);
        bookRepository.save(book);
        memberRepository.save(member);

        IssueRecord record = findOpenRecord(bookId, memberId);
        if (record != null) {
            record.markReturned(LocalDateTime.now());
        }
        return record;
    }

    @Override
    public List<IssueRecord> getIssueHistory() {
        return new ArrayList<>(issueHistory);
    }

    private IssueRecord findOpenRecord(String bookId, String memberId) {
        for (int i = issueHistory.size() - 1; i >= 0; i--) {
            IssueRecord record = issueHistory.get(i);
            if (record.getBookId().equals(bookId)
                    && record.getMemberId().equals(memberId)
                    && !record.isReturned()) {
                return record;
            }
        }
        return null;
    }
}
