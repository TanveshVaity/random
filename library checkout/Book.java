public class Book {

    private int privateId;
    private String title;
    private Status status;

    public Book(int privateId, String title) {
        this.privateId = privateId;
        this.title = title;
        this.status = Status.AVAILABLE;
    }

    public enum Status {
        AVAILABLE, BORROWED
    }

    public int getBookId() {
        return privateId;
    }

    public String getTitle() {
        return title;
    }

    public Status getBookStatus() {
        return status;
    }

    public void setBookStatus(Status status) {
        this.status = status;
    }
}