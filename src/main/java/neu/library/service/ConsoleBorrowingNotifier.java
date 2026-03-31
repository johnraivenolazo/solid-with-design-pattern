package neu.library.service;

public class ConsoleBorrowingNotifier implements BorrowingNotifier {
    @Override
    public void notifyEvent(String message) {
        System.out.println(message);
    }
}
