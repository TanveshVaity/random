public class Library {
    private Map<Integer, Book> books;
    Member member;

    public Library() {
        this.books = new HashMap<>();
    }

    public void addBooks(Book book){
        books.put(book.getBookId(), book);
    }

    public void borrow(Member member, int privateId){
        Book book = books.get(privateId);
        if (book == null) {
            throw new IllegalArgumentException("Book not found");
        }
        if(book.getBookStatus != Book.Status.AVAILABLE){
            throw new IllegalArgumentException("Books is not avaiable");
        }
        member.borrowBook(book);
    }
}
