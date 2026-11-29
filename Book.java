public class Book {
    String bookId;
    String title;
    String author;
    boolean isIssued;
    String issuedTo;

    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.issuedTo = "";
    }
}