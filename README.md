# solid-with-design-pattern

## Problem Statement

The NEU Library currently uses a `Student` object with methods like `borrowBook(title)` and `borrowJournal(title)`, which tightly couples high-level logic to specific low-level resource types.

This project refactors the system to follow the **Dependency Inversion Principle (DIP)** while also preserving the other SOLID principles:

- **SRP**: each class has one clear responsibility.
- **OCP**: new resource types can be introduced without modifying existing borrowing logic.
- **LSP**: all resource implementations are substitutable via shared abstractions.
- **ISP**: small interfaces are used for focused contracts.
- **DIP**: high-level borrowing workflow depends on abstractions, not concrete resource classes.

The new design supports existing resource types and future ones such as `AudioBook` and `EJournal` without changing the `BorrowingService`.

## UML Preview (GitHub)

```mermaid
classDiagram
    class Student {
      -studentId: String
      -name: String
      +getStudentId() String
      +getName() String
    }

    class LibraryResource {
      <<interface>>
      +getTitle() String
      +getType() String
    }

    class Borrowable {
      <<interface>>
      +borrow(borrowerId: String) boolean
      +returnResource() boolean
      +isBorrowed() boolean
    }

    class AbstractBorrowableResource {
      -title: String
      -type: String
      -borrowed: boolean
    }

    class Book
    class Journal
    class Thesis
    class Capstone
    class Newspaper
    class AudioBook
    class EJournal

    class ResourceRepository {
      <<interface>>
      +addResource(resource: Borrowable)
      +findByTitle(title: String) Optional~Borrowable~
      +findAll() Collection~Borrowable~
    }

    class InMemoryResourceRepository

    class BorrowingNotifier {
      <<interface>>
      +notifyEvent(message: String)
    }

    class ConsoleBorrowingNotifier

    class BorrowingService {
      -repository: ResourceRepository
      -notifier: BorrowingNotifier
      +borrowResource(student: Student, title: String) boolean
      +returnResource(student: Student, title: String) boolean
    }

    class TestProgram {
      +main(args: String[]) void
    }

    LibraryResource <|-- Borrowable
    Borrowable <|.. AbstractBorrowableResource

    AbstractBorrowableResource <|-- Book
    AbstractBorrowableResource <|-- Journal
    AbstractBorrowableResource <|-- Thesis
    AbstractBorrowableResource <|-- Capstone
    AbstractBorrowableResource <|-- Newspaper
    AbstractBorrowableResource <|-- AudioBook
    AbstractBorrowableResource <|-- EJournal

    ResourceRepository <|.. InMemoryResourceRepository
    BorrowingNotifier <|.. ConsoleBorrowingNotifier

    BorrowingService --> ResourceRepository
    BorrowingService --> BorrowingNotifier
    BorrowingService --> Student

    TestProgram --> BorrowingService
    TestProgram --> InMemoryResourceRepository
    TestProgram --> ConsoleBorrowingNotifier
    TestProgram --> Student
```

## Proposed UML Class Diagram (PlantUML)

```plantuml
@startuml
skinparam classAttributeIconSize 0

class Student {
  - studentId: String
  - name: String
  + getStudentId(): String
  + getName(): String
}

interface LibraryResource {
  + getTitle(): String
  + getType(): String
}

interface Borrowable {
  + borrow(borrowerId: String): boolean
  + returnResource(): boolean
  + isBorrowed(): boolean
}

abstract class AbstractBorrowableResource {
  - title: String
  - type: String
  - borrowed: boolean
}

class Book
class Journal
class Thesis
class Capstone
class Newspaper
class AudioBook
class EJournal

interface ResourceRepository {
  + addResource(resource: Borrowable): void
  + findByTitle(title: String): Optional<Borrowable>
  + findAll(): Collection<Borrowable>
}

class InMemoryResourceRepository

interface BorrowingNotifier {
  + notifyEvent(message: String): void
}

class ConsoleBorrowingNotifier

class BorrowingService {
  - repository: ResourceRepository
  - notifier: BorrowingNotifier
  + borrowResource(student: Student, title: String): boolean
  + returnResource(student: Student, title: String): boolean
}

class TestProgram {
  + main(args: String[]): void
}

LibraryResource <|-- Borrowable
Borrowable <|.. AbstractBorrowableResource

AbstractBorrowableResource <|-- Book
AbstractBorrowableResource <|-- Journal
AbstractBorrowableResource <|-- Thesis
AbstractBorrowableResource <|-- Capstone
AbstractBorrowableResource <|-- Newspaper
AbstractBorrowableResource <|-- AudioBook
AbstractBorrowableResource <|-- EJournal

ResourceRepository <|.. InMemoryResourceRepository
BorrowingNotifier <|.. ConsoleBorrowingNotifier

BorrowingService --> ResourceRepository
BorrowingService --> BorrowingNotifier
BorrowingService --> Student

TestProgram --> BorrowingService
TestProgram --> InMemoryResourceRepository
TestProgram --> ConsoleBorrowingNotifier
TestProgram --> Student
@enduml
```

## Project Structure

```text
src/main/java/neu/library/
	TestProgram.java
	domain/Student.java
	repository/
		InMemoryResourceRepository.java
		ResourceRepository.java
	resources/
		AbstractBorrowableResource.java
		AudioBook.java
		Book.java
		Borrowable.java
		Capstone.java
		EJournal.java
		Journal.java
		LibraryResource.java
		Newspaper.java
		Thesis.java
	service/
		BorrowingNotifier.java
		BorrowingService.java
		ConsoleBorrowingNotifier.java
```