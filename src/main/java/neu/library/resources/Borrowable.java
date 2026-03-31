package neu.library.resources;

public interface Borrowable extends LibraryResource {
    boolean borrow(String borrowerId);
    boolean returnResource();
    boolean isBorrowed();
}
