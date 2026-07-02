# Library Management System — Low-Level Design (LLD)

## 1. Project Overview
A Java implementation of a Library Management System that models real-world
library operations — adding books, registering members, issuing and
returning books, and tracking availability — using clean OOP and SOLID
design principles. Built as a runnable, in-memory system (no external
database required) to keep the focus on class design and responsibility
separation rather than infrastructure.

## 2. Problem Statement
Design and implement a Library Management System that supports:
- Adding and managing books in the library
- Registering and managing members
- Issuing a book to a member
- Returning a book
- Tracking whether a book is available or issued
- Preventing issuing of unavailable (already-issued) books

## 3. High-Level Design

### Layers
```
Main / Library (facade)
        │
   Service Layer      → CatalogService, MemberService, IssueService
        │
 Repository Layer      → BookRepository, MemberRepository
        │
   Model Layer         → Book, Member, IssueRecord
```

- **Model layer** — plain entities (`Book`, `Member`, `IssueRecord`) with no
  business logic beyond simple state transitions (e.g. `markIssued()`).
- **Repository layer** — interfaces (`BookRepository`, `MemberRepository`)
  abstract away storage. `InMemory*` classes are the current implementation;
  a database-backed implementation could be dropped in without touching any
  service code.
- **Service layer** — where business rules live, split by responsibility:
  - `CatalogService`: add/remove/search books
  - `MemberService`: register/lookup members
  - `IssueService`: issue/return workflow and availability enforcement
- **Library (facade)** — wires repositories and services together and gives
  callers (like `Main`) one simple entry point instead of exposing internal
  wiring.

### Why split Catalog / Member / Issue into three services instead of one "LibraryService"?
Each has a distinct reason to change: catalog rules (e.g. adding search
filters) are unrelated to member rules (e.g. membership tiers), which are
unrelated to issue/return rules (e.g. due dates, fines). Bundling them into
one class would violate the Single Responsibility Principle and make the
class harder to test and extend in isolation.

### Why model `Book` as an individual copy rather than a shared catalog entry?
A real library can hold multiple physical copies of the same ISBN. Modeling
each `Book` instance as one trackable copy (with its own id and status)
lets the system issue/return and report availability per copy, rather than
per title — which is closer to how issuing actually works.

## 4. Key Classes and Responsibilities

| Class | Responsibility |
|---|---|
| `Book` | Represents one physical book copy; holds id, ISBN, title, author, and `BookStatus` |
| `Member` | Represents a registered member; tracks which book IDs they currently hold |
| `IssueRecord` | Represents one issue/return transaction with timestamps |
| `BookStatus` (enum) | `AVAILABLE` / `ISSUED` |
| `BookRepository` / `InMemoryBookRepository` | Storage abstraction/implementation for books |
| `MemberRepository` / `InMemoryMemberRepository` | Storage abstraction/implementation for members |
| `CatalogService` / `CatalogServiceImpl` | Add, remove, search, and list books |
| `MemberService` / `MemberServiceImpl` | Register and look up members |
| `IssueService` / `IssueServiceImpl` | Issue/return books; enforces the "no issuing an unavailable book" rule; keeps transaction history |
| `Library` | Facade that wires repositories + services and exposes them to client code |
| `Main` | Runnable demo exercising the full flow, including the failure case |

### Custom Exceptions
| Exception | Thrown when |
|---|---|
| `BookNotFoundException` | A referenced book id doesn't exist |
| `MemberNotFoundException` | A referenced member id doesn't exist |
| `BookNotAvailableException` | Attempting to issue a book that is already issued |
| `InvalidReturnException` | Attempting to return a book not currently held by that member |

## 5. SOLID Principles Applied
- **S — Single Responsibility**: Catalog, Member, and Issue concerns are in
  separate services; models hold no business logic; repositories only
  handle storage.
- **O — Open/Closed**: New repository implementations (e.g. a database
  version) or new service implementations can be added by implementing the
  existing interfaces, without modifying existing service or model code.
- **L — Liskov Substitution**: Any `BookRepository`/`MemberRepository`
  implementation can replace `InMemoryBookRepository`/`InMemoryMemberRepository`
  without breaking callers, since services only rely on the interface
  contract.
- **I — Interface Segregation**: `BookRepository` and `MemberRepository` are
  separate interfaces (not one bloated `Repository`), so implementers and
  consumers only depend on what they actually use.
- **D — Dependency Inversion**: Services depend on repository *interfaces*,
  injected via constructor — never on the concrete `InMemory*` classes
  directly. `Library` is the only place concrete implementations are chosen.

## 6. Folder Structure
```
library-management-system/
├── README.md
└── src/main/java/com/library/
    ├── Main.java                          # Runnable demo
    ├── Library.java                       # Facade wiring repositories + services
    ├── enums/
    │   └── BookStatus.java
    ├── model/
    │   ├── Book.java
    │   ├── Member.java
    │   └── IssueRecord.java
    ├── exception/
    │   ├── BookNotFoundException.java
    │   ├── MemberNotFoundException.java
    │   ├── BookNotAvailableException.java
    │   └── InvalidReturnException.java
    ├── repository/
    │   ├── BookRepository.java
    │   ├── InMemoryBookRepository.java
    │   ├── MemberRepository.java
    │   └── InMemoryMemberRepository.java
    └── service/
        ├── CatalogService.java
        ├── MemberService.java
        ├── IssueService.java
        └── impl/
            ├── CatalogServiceImpl.java
            ├── MemberServiceImpl.java
            └── IssueServiceImpl.java
```

## 7. Instructions to Run
Requires a JDK (11+; developed/tested on JDK 21). No external dependencies
or build tool needed.

```bash
# From the project root:
find src -name "*.java" > sources.txt
javac -d out @sources.txt
java -cp out com.library.Main
```

### Expected output (abridged)
```
Added: Book{... title='Clean Code' ... status=AVAILABLE}
Issued 'Clean Code' to Alice
Book status now: ISSUED
Expected failure: Book with id ... is not available for issue
Returned 'Clean Code' by Alice
Book status now: AVAILABLE
Issued 'Clean Code' to Bob
```

`Main.java` demonstrates the full functional flow: adding books, registering
members, issuing a book, attempting (and correctly failing) to issue an
already-issued book to a second member, returning it, and re-issuing it —
plus a printed transaction history.
