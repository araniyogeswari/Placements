
import java.sql.*;
import java.util.Scanner;

public class LibraryBookManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/library_db";
        String user = "root";
        String pass = "_Araniyogi97";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            int choice;
            do {
                System.out.println("\n1.Insert Book\n2.Display Books\n3.Search Book");
                System.out.println("4.Update Book\n5.Delete Book");
                System.out.println("6.Available Books\n7.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Book Name: ");
                        String name = sc.nextLine();
                        System.out.print("Author: ");
                        String author = sc.nextLine();
                        System.out.print("Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Available Copies: ");
                        int copies = sc.nextInt();

                        PreparedStatement insert = con.prepareStatement(
                            "INSERT INTO books(book_name,author,price,available_copies) VALUES(?,?,?,?)");
                        insert.setString(1, name);
                        insert.setString(2, author);
                        insert.setDouble(3, price);
                        insert.setInt(4, copies);
                        System.out.println(insert.executeUpdate() > 0 ? "Book inserted." : "Insertion failed.");
                        insert.close();
                        break;

                    case 2:
                    case 6:
                        String query = choice == 2 ? "SELECT * FROM books" :
                            "SELECT * FROM books WHERE available_copies > 0";
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(query);
                        while (rs.next()) {
                            System.out.println(rs.getInt("book_id") + " | " +
                                rs.getString("book_name") + " | " +
                                rs.getString("author") + " | " +
                                rs.getDouble("price") + " | " +
                                rs.getInt("available_copies"));
                        }
                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        PreparedStatement search = con.prepareStatement(
                            "SELECT * FROM books WHERE book_id=?");
                        search.setInt(1, id);
                        ResultSet result = search.executeQuery();
                        if (result.next()) {
                            System.out.println("ID: " + result.getInt("book_id"));
                            System.out.println("Name: " + result.getString("book_name"));
                            System.out.println("Author: " + result.getString("author"));
                            System.out.println("Price: " + result.getDouble("price"));
                            System.out.println("Copies: " + result.getInt("available_copies"));
                        } else {
                            System.out.println("Book not found.");
                        }
                        result.close();
                        search.close();
                        break;

                    case 4:
                        System.out.print("Book ID: ");
                        id = sc.nextInt();
                        System.out.print("New Price: ");
                        price = sc.nextDouble();
                        System.out.print("New Available Copies: ");
                        copies = sc.nextInt();
                        PreparedStatement update = con.prepareStatement(
                            "UPDATE books SET price=?,available_copies=? WHERE book_id=?");
                        update.setDouble(1, price);
                        update.setInt(2, copies);
                        update.setInt(3, id);
                        System.out.println(update.executeUpdate() > 0 ? "Book updated." : "Book not found.");
                        update.close();
                        break;

                    case 5:
                        System.out.print("Enter Book ID: ");
                        id = sc.nextInt();
                        PreparedStatement delete = con.prepareStatement(
                            "DELETE FROM books WHERE book_id=?");
                        delete.setInt(1, id);
                        System.out.println(delete.executeUpdate() > 0 ? "Book deleted." : "Book not found.");
                        delete.close();
                        break;

                    case 7:
                        System.out.println("Library system closed.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != 7);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
