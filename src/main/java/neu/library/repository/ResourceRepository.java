package neu.library.repository;

import neu.library.resources.Borrowable;

import java.util.Collection;
import java.util.Optional;

public interface ResourceRepository {
    void addResource(Borrowable resource);
    Optional<Borrowable> findByTitle(String title);
    Collection<Borrowable> findAll();
}
