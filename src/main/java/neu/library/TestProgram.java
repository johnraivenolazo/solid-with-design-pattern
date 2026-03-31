package neu.library;

import neu.library.domain.Student;
import neu.library.repository.InMemoryResourceRepository;
import neu.library.repository.ResourceRepository;
import neu.library.resources.AudioBook;
import neu.library.resources.Book;
import neu.library.resources.Capstone;
import neu.library.resources.EJournal;
import neu.library.resources.Journal;
import neu.library.resources.Newspaper;
import neu.library.resources.Thesis;
import neu.library.service.BorrowingNotifier;
import neu.library.service.BorrowingService;
import neu.library.service.ConsoleBorrowingNotifier;

public class TestProgram {
    public static void main(String[] args) {
        ResourceRepository repository = new InMemoryResourceRepository();
        BorrowingNotifier notifier = new ConsoleBorrowingNotifier();
        BorrowingService borrowingService = new BorrowingService(repository, notifier);

        repository.addResource(new Book("Design Patterns"));
        repository.addResource(new Journal("Nature - Volume 50"));
        repository.addResource(new Thesis("Distributed Systems Thesis"));
        repository.addResource(new Capstone("Library Automation Capstone"));
        repository.addResource(new Newspaper("NEU Daily News"));

        // New resource types are introduced without changing BorrowingService.
        repository.addResource(new AudioBook("Clean Code Audio"));
        repository.addResource(new EJournal("AI Research eJournal"));

        Student student = new Student("2026-0001", "Juan Dela Cruz");

        assertCondition(borrowingService.borrowResource(student, "Design Patterns"), "Book should be borrowable.");
        assertCondition(!borrowingService.borrowResource(student, "Design Patterns"), "Borrowing same item twice should fail.");
        assertCondition(borrowingService.borrowResource(student, "AI Research eJournal"), "EJournal should be borrowable.");
        assertCondition(borrowingService.borrowResource(student, "Clean Code Audio"), "AudioBook should be borrowable.");
        assertCondition(!borrowingService.borrowResource(student, "Unknown Resource"), "Unknown title should fail.");
        assertCondition(borrowingService.returnResource(student, "Design Patterns"), "Borrowed book should be returnable.");
        assertCondition(!borrowingService.returnResource(student, "Design Patterns"), "Returning non-borrowed item should fail.");

        System.out.println("All DIP/SOLID validations passed.");
    }

    private static void assertCondition(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException("Validation failed: " + message);
        }
    }
}
