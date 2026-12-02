import java.util.*;

public class Member {

    String name;
    List<Book> books;

    public Member(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public boolean alreadyBorrowed(Book book) {

        for (Book borrowedBook : books) {
            if (borrowedBook.getBookId() == book.getBookId()) {
                return true;
            }
        }

        return false;
    }

    public boolean hasBorrowed(Book book) {

        for (Book borrowedBook : books) {
            if (borrowedBook.getBookId() == book.getBookId()) {
                return true;
            }
        }

        return false;
    }

    public void borrowBook(Book book) {
        books.add(book);
    }

    public void returnBook(Book book) {
        books.remove(book);
    }
}