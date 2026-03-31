package neu.library.resources;

public class AudioBook extends AbstractBorrowableResource {
    public AudioBook(String title) {
        super(title, "AudioBook");
    }
}
