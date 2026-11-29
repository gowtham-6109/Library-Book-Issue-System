Library Book Issue System

A simple console-based Java application to manage book records, issuing, and returning in a school library.

Features:
1. Add Book - Add new books with unique Book ID check
2. List Books - View all books with Available / Issued status
3. Issue Book - Issue available books to students
4. Return Book - Return issued books back to library
5. Summary - Display total, issued, and available book counts
6. Exit - Close the application

Files:
- Book.java : Stores book details (bookId, title, author, isIssued, issuedTo)
- Library.java : Contains ArrayList of books and all menu methods
- Main.java : Displays menu and handles user inputs

How to Compile and Run:
1. Open terminal inside the project folder.
2. Compile the Java files:
   javac Main.java
3. Run the program:
   java Main