import java.util.*;

public class Library {

    private Map<Integer, Book> books;
    private FeePolicy feePolicy;

    public Library(FeePolicy feePolicy) {
        this.books = new HashMap<>();
        this.feePolicy = feePolicy;
    }

    public void addBooks(Book book) {
        books.put(book.getBookId(), book);
    }

    public void borrow(Member member, int privateId) {

        Book book = books.get(privateId);

        if (book == null) {
            throw new IllegalArgumentException("Book not found");
        }

        if (book.getBookStatus() != Book.Status.AVAILABLE) {
            throw new IllegalArgumentException("Book is not available");
        }

        if (member.alreadyBorrowed(book)) {
            throw new IllegalArgumentException("You already borrowed this book");
        }

        if (member.getBooks().size() >= 3) {
            throw new IllegalArgumentException("You can borrow max 3 books");
        }

        member.borrowBook(book);
        book.setBookStatus(Book.Status.BORROWED);
    }

    public void returnBook(Member member, int privateId) {

        Book book = books.get(privateId);

        if (book == null) {
            throw new IllegalArgumentException("Book not found");
        }

        if (!member.hasBorrowed(book)) {
            throw new IllegalArgumentException("You haven't borrowed this book");
        }

        member.returnBook(book);
        book.setBookStatus(Book.Status.AVAILABLE);
    }

    public double calculateFee(int daysLate) {
        return feePolicy.fee(daysLate);
    }
}