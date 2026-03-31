package neu.library.repository;

import neu.library.resources.Borrowable;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

public class InMemoryResourceRepository implements ResourceRepository {
    private final Map<String, Borrowable> resourcesByTitle = new LinkedHashMap<>();

    @Override
    public void addResource(Borrowable resource) {
        resourcesByTitle.put(normalize(resource.getTitle()), resource);
    }

    @Override
    public Optional<Borrowable> findByTitle(String title) {
        return Optional.ofNullable(resourcesByTitle.get(normalize(title)));
    }

    @Override
    public Collection<Borrowable> findAll() {
        return Collections.unmodifiableCollection(resourcesByTitle.values());
    }

    private String normalize(String title) {
        return title == null ? "" : title.trim().toLowerCase(Locale.ROOT);
    }
}
