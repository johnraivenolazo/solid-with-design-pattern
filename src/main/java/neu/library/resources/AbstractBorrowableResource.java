package neu.library.resources;

public abstract class AbstractBorrowableResource implements Borrowable {
    private final String title;
    private final String type;
    private boolean borrowed;

    protected AbstractBorrowableResource(String title, String type) {
        this.title = title;
        this.type = type;
        this.borrowed = false;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public boolean borrow(String borrowerId) {
        if (borrowed) {
            return false;
        }
        borrowed = true;
        return true;
    }

    @Override
    public boolean returnResource() {
        if (!borrowed) {
            return false;
        }
        borrowed = false;
        return true;
    }

    @Override
    public boolean isBorrowed() {
        return borrowed;
    }
}
