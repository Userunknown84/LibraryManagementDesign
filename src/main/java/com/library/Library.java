package com.library;

import com.library.repository.BookRepository;
import com.library.repository.InMemoryBookRepository;
import com.library.repository.InMemoryMemberRepository;
import com.library.repository.MemberRepository;
import com.library.service.CatalogService;
import com.library.service.IssueService;
import com.library.service.MemberService;
import com.library.service.impl.CatalogServiceImpl;
import com.library.service.impl.IssueServiceImpl;
import com.library.service.impl.MemberServiceImpl;

/**
 * Facade that wires up repositories and services and exposes a single,
 * simple entry point to the whole system. Keeps client code (e.g. Main,
 * or a future REST controller) from having to know about the internal
 * repository/service wiring at all.
 */
public class Library {

    private final CatalogService catalogService;
    private final MemberService memberService;
    private final IssueService issueService;

    public Library() {
        BookRepository bookRepository = new InMemoryBookRepository();
        MemberRepository memberRepository = new InMemoryMemberRepository();

        this.catalogService = new CatalogServiceImpl(bookRepository);
        this.memberService = new MemberServiceImpl(memberRepository);
        this.issueService = new IssueServiceImpl(bookRepository, memberRepository);
    }

    public CatalogService getCatalogService() {
        return catalogService;
    }

    public MemberService getMemberService() {
        return memberService;
    }

    public IssueService getIssueService() {
        return issueService;
    }
}
