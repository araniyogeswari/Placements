import java.util.Scanner;

class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean issued;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return issued; }

    public void issueBook() {
        if (issued) {
            System.out.println("Book is already issued.");
        } else {
            issued = true;
            System.out.println("Book issued successfully.");
        }
    }

    public void returnBook() {
        if (!issued) {
            System.out.println("Book was not issued.");
        } else {
            issued = false;
            System.out.println("Book returned successfully.");
        }
    }

    public void displayDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (issued ? "Issued" : "Available"));
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter book title: ");
        String title = sc.nextLine();

        System.out.print("Enter author name: ");
        String author = sc.nextLine();

        Book book = new Book(id, title, author);

        int choice;
        do {
            System.out.println("\n1. Display book");
            System.out.println("2. Issue book");
            System.out.println("3. Return book");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    book.displayDetails();
                    break;
                case 2:
                    book.issueBook();
                    break;
                case 3:
                    book.returnBook();
                    break;
                case 0:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
