public class Book {
    int privateId;
    String title;
    Status status;

    public Book(int privateId, String title){
        this.privateId = privateId;
        this.title = title;
        this.status = Status.AVAILABLE;
    }

    public enum Status{
        AVAILABLE,
        BORROWED
    }

    public int getBookId() {
        return privateId;
    }

    public Status getBookStatus(){
        return status;
    }

    public void setBookStatus(Status status){
        this.status = status;
    }
}
