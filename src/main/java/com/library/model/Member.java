package com.library.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Represents a registered library member who can borrow books.
 *
 * Keeps track of the set of book IDs currently issued to this member, so the
 * system can enforce rules such as "a member cannot re-issue a book they
 * already hold" without needing to scan the entire catalog.
 */
public class Member {

    private final String id;
    private final String name;
    private final String email;
    private final Set<String> issuedBookIds;

    public Member(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.issuedBookIds = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Set<String> getIssuedBookIds() {
        return issuedBookIds;
    }

    public void addIssuedBook(String bookId) {
        issuedBookIds.add(bookId);
    }

    public void removeIssuedBook(String bookId) {
        issuedBookIds.remove(bookId);
    }

    public boolean hasIssuedBook(String bookId) {
        return issuedBookIds.contains(bookId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member member = (Member) o;
        return id.equals(member.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Member{id='%s', name='%s', email='%s', issuedBooks=%s}",
                id, name, email, issuedBookIds);
    }
}
