import java.util.*;

public class Maintain {
    static LibraryDAO dao = new LibraryDAO();
    static ArrayList<Book> books;
    static HashSet<String> authors;
    static HashMap<Integer, Book> bookMap;

    static void refresh() throws Exception {
        books = dao.getAllBooks();
        authors = new HashSet<>();
        bookMap = new HashMap<>();

        for (Book b : books) {
            authors.add(b.getAuthor());
            bookMap.put(b.getId(), b);
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        refresh();

        while (true) {
            System.out.println("\n1.Display Books");
            System.out.println("2.Display Authors");
            System.out.println("3.Search Book");
            System.out.println("4.Insert Book");
            System.out.println("5.Update Availability");
            System.out.println("6.Delete Book");
            System.out.println("7.Filter by Author");
            System.out.println("8.Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (Book b : books)
                        System.out.println(b);
                    break;

                case 2:
                    System.out.println(authors);
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    Book b = bookMap.get(id);

                    if (b != null)
                        System.out.println(b);
                    else
                        System.out.println("Book not found");
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Book Name: ");
                    String name = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Available Copies: ");
                    int copies = sc.nextInt();

                    if (price < 0 || copies < 0) {
                        System.out.println("Invalid price or copies");
                        break;
                    }

                    dao.insertBook(new Book(name, author, price, copies));
                    refresh();
                    System.out.println("Book inserted successfully");
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    System.out.print("Enter Available Copies: ");
                    copies = sc.nextInt();

                    if (dao.updateAvailability(id, copies)) {
                        refresh();
                        System.out.println("Availability updated successfully");
                    } else {
                        System.out.println("Book not found");
                    }
                    break;

                case 6:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    if (dao.deleteBook(id)) {
                        refresh();
                        System.out.println("Book deleted successfully");
                    } else {
                        System.out.println("Book not found");
                    }
                    break;

                case 7:
                    sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    author = sc.nextLine();

                    boolean found = false;

                    for (Book book : books) {
                        if (book.getAuthor().equalsIgnoreCase(author)) {
                            System.out.println(book);
                            found = true;
                        }
                    }

                    if (!found)
                        System.out.println("No books found");
                    break;

                case 8:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}