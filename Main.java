import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        Library lib = new Library();
        boolean value = true;
        System.out.println("----------------------------------------------");
        System.out.println("---  Welcome to Library Book Issue System  ---");
        System.out.println("----------------------------------------------");

        while (value) {
            System.out.println("1. Add Book");
            System.out.println("2. List All Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Summary");
            System.out.println("6. Exit");
            System.out.print("Enter your choice : ");

            int choice = 0;
            try {
                choice = Integer.parseInt(scan.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number between 1 and 6");
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter Book ID : ");
                String id = scan.nextLine().trim();
                System.out.print("Enter Book Title : ");
                String title = scan.nextLine().trim();
                System.out.print("Enter Author Name : ");
                String author = scan.nextLine().trim();
                lib.addBook(id, title, author);
            } 
            else if (choice == 2) {
                lib.listBooks();
            } 
            else if (choice == 3) {
                System.out.print("Enter Book ID to issue : ");
                String id = scan.nextLine().trim();
                System.out.print("Enter Student Name : ");
                String name = scan.nextLine().trim();
                lib.issueBook(id, name);
            } 
            else if (choice == 4) {
                System.out.print("Enter Book ID to return : ");
                String id = scan.nextLine().trim();
                lib.returnBook(id);
            } 
            else if (choice == 5) {
                lib.showSummary();
            } 
            else if (choice == 6) {
                System.out.println("Thank you. Exiting...");
                value = false;
            } 
            else {
                System.out.println("Please enter valid option (1 to 6)");
            }
        }
    }
}