package neu.library.service;

import neu.library.domain.Student;
import neu.library.repository.ResourceRepository;
import neu.library.resources.Borrowable;

import java.util.Optional;

public class BorrowingService {
    private final ResourceRepository repository;
    private final BorrowingNotifier notifier;

    public BorrowingService(ResourceRepository repository, BorrowingNotifier notifier) {
        this.repository = repository;
        this.notifier = notifier;
    }

    public boolean borrowResource(Student student, String title) {
        Optional<Borrowable> maybeResource = repository.findByTitle(title);
        if (maybeResource.isEmpty()) {
            notifier.notifyEvent("Borrow failed: no resource found for title '" + title + "'.");
            return false;
        }

        Borrowable resource = maybeResource.get();
        boolean borrowed = resource.borrow(student.getStudentId());
        if (!borrowed) {
            notifier.notifyEvent("Borrow failed: " + resource.getType() + " '" + resource.getTitle() + "' is already borrowed.");
            return false;
        }

        notifier.notifyEvent("Borrow success: " + student.getName() + " borrowed " + resource.getType() + " '" + resource.getTitle() + "'.");
        return true;
    }

    public boolean returnResource(Student student, String title) {
        Optional<Borrowable> maybeResource = repository.findByTitle(title);
        if (maybeResource.isEmpty()) {
            notifier.notifyEvent("Return failed: no resource found for title '" + title + "'.");
            return false;
        }

        Borrowable resource = maybeResource.get();
        boolean returned = resource.returnResource();
        if (!returned) {
            notifier.notifyEvent("Return failed: " + resource.getType() + " '" + resource.getTitle() + "' is not currently borrowed.");
            return false;
        }

        notifier.notifyEvent("Return success: " + student.getName() + " returned " + resource.getType() + " '" + resource.getTitle() + "'.");
        return true;
    }
}
