import java.util.ArrayList;

public class Library{
    ArrayList<Book> books = new ArrayList<>();

    public Library(){
        books.add(new Book("A001", "Wings of Fire", "APJ Abdul Kalam"));
        books.add(new Book("A002", "Ponniyin Selvan", "Kalki"));
        books.add(new Book("A003", "Malgudi Days", "R.K.Narayan"));
        books.add(new Book("A004", "The Alchemist", "Paulo Coelho"));
        books.add(new Book("A005", "Harry Potter", "J.K.Rowling"));
    }

    public void addBook(String id, String title, String author) {
        if (id.equals("") || title.equals("") || author.equals("")) {
            System.out.println("Fields cannot be empty");
            return;
        }

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).bookId.equalsIgnoreCase(id)) {
                System.out.println("Book ID already exists");
                return;
            }
        }

        books.add(new Book(id, title, author));
        System.out.println("Book added successfully");
    }

    public void listBooks() {
        if (books.size() == 0) {
            System.out.println("No books available");
            return;
        }

        System.out.println("-----------------------------------------");
        System.out.println("ID  -    Title    -    Author      -     Status");
        System.out.println("-----------------------------------------");

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            String status = "Available";
            if (b.isIssued == true) {
                status = "Issued to " + b.issuedTo;
            }
            System.out.println(b.bookId + " - "+ b.title + "   -  " + b.author + "   -  " + status);
        }
        System.out.println("------------------------------------------------------------------");
    }

    public void issueBook(String id, String studentName) {
        if (studentName.equals("")) {
            System.out.println("Student name cannot be empty");
            return;
        }

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).bookId.equalsIgnoreCase(id)) {
                if (books.get(i).isIssued == true) {
                    System.out.println("Book is already issued to " + books.get(i).issuedTo);
                    return;
                }
                books.get(i).isIssued = true;
                books.get(i).issuedTo = studentName;
                System.out.println("Book issued successfully to " + studentName);
                return;
            }
        }
        System.out.println("Book not found");
    }

    public void returnBook(String id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).bookId.equalsIgnoreCase(id)) {
                if (books.get(i).isIssued == false) {
                    System.out.println("Book is already available in library");
                    return;
                }
                books.get(i).isIssued = false;
                books.get(i).issuedTo = "";
                System.out.println("Book returned successfully");
                return;
            }
        }
        System.out.println("Book not found");
    }

    public void showSummary() {
        int total = books.size();
        int issuedCount = 0;

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).isIssued == true) {
                issuedCount++;
            }
        }

        int availableCount = total - issuedCount;

        System.out.println("----- Library Summary -----");
        System.out.println("Total Books     : " + total);
        System.out.println("Issued Books    : " + issuedCount);
        System.out.println("Available Books : " + availableCount);
        System.out.println("---------------------------");
    }
}