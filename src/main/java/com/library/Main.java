package com.library;

import com.library.exception.BookNotAvailableException;
import com.library.model.Book;
import com.library.model.Member;

/**
 * Demonstrates the Library Management System end to end:
 * adding books, registering members, issuing, attempting an invalid
 * issue, and returning a book.
 */
public class Main {

    public static void main(String[] args) {
        Library library = new Library();

        // 1. Add books to the catalog
        Book book1 = library.getCatalogService().addBook("978-0132350884", "Clean Code", "Robert C. Martin");
        Book book2 = library.getCatalogService().addBook("978-0201633610", "Design Patterns", "GoF");
        System.out.println("Added: " + book1);
        System.out.println("Added: " + book2);

        // 2. Register members
        Member alice = library.getMemberService().registerMember("Alice", "alice@example.com");
        Member bob = library.getMemberService().registerMember("Bob", "bob@example.com");
        System.out.println("Registered: " + alice);
        System.out.println("Registered: " + bob);

        // 3. Issue a book
        library.getIssueService().issueBook(book1.getId(), alice.getId());
        System.out.println("Issued '" + book1.getTitle() + "' to " + alice.getName());
        System.out.println("Book status now: " + library.getCatalogService().getBook(book1.getId()).getStatus());

        // 4. Attempt to issue the SAME book to another member -> should fail
        try {
            library.getIssueService().issueBook(book1.getId(), bob.getId());
        } catch (BookNotAvailableException e) {
            System.out.println("Expected failure: " + e.getMessage());
        }

        // 5. Return the book
        library.getIssueService().returnBook(book1.getId(), alice.getId());
        System.out.println("Returned '" + book1.getTitle() + "' by " + alice.getName());
        System.out.println("Book status now: " + library.getCatalogService().getBook(book1.getId()).getStatus());

        // 6. Now Bob can issue it successfully
        library.getIssueService().issueBook(book1.getId(), bob.getId());
        System.out.println("Issued '" + book1.getTitle() + "' to " + bob.getName());

        // 7. Print full transaction history
        System.out.println("\n--- Issue History ---");
        library.getIssueService().getIssueHistory().forEach(System.out::println);
    }
}
