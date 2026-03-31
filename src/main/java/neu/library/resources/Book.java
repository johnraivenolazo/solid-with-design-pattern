package neu.library.resources;

public class Book extends AbstractBorrowableResource {
    public Book(String title) {
        super(title, "Book");
    }
}
