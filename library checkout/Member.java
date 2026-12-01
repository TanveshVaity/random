import java.util.*;
public class Member {
    String name;
    List<Book> books;

    public Member(String name){
        this.name = name;
        this.books = new ArrayList<>();
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public void borrowBook(Book book) {
        if (books.size() >= 3) {
            throw new IllegalArgumentException("You can borrow max 3 books");
        }
        for (Book borrowedBook : books) {
            if (borrowedBook.getId() == book.getId()) {
                throw new IllegalArgumentException("You already borrowed this book");
            }
        }
        books.add(book);
    }
}
