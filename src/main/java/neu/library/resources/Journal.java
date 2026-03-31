package neu.library.resources;

public class Journal extends AbstractBorrowableResource {
    public Journal(String title) {
        super(title, "Journal");
    }
}
