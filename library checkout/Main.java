import java.util.*;

public class Main {

    public static void main(String[] args) {

        FeePolicy standardFee = new StandardFee();
        FeePolicy studentFee = new StudentFee();

        Library library = new Library(standardFee);

        List<Book> books = new ArrayList<>();

        books.add(new Book(1, "Clean Code"));
        books.add(new Book(2, "Effective Java"));
        books.add(new Book(3, "Design Patterns"));
        books.add(new Book(4, "The Pragmatic Programmer"));

        for (Book book : books) {
            library.addBooks(book);
        }

        Member member = new Member("John");

        library.borrow(member, 1);
        library.borrow(member, 2);
        library.borrow(member, 3);

        System.out.println("Borrowed Books:");

        for (Book book : member.getBooks()) {
            System.out.println(book.getTitle());
        }

        library.returnBook(member, 1);

        System.out.println("\nAfter Returning Book:");

        for (Book book : member.getBooks()) {
            System.out.println(book.getTitle());
        }

        System.out.println("\nBook Status:");
        System.out.println(books.get(0).getBookStatus());

        System.out.println("\nLate Fees:");

        System.out.println("Standard: " + standardFee.fee(10));
        System.out.println("Student: " + studentFee.fee(30));
    }
}