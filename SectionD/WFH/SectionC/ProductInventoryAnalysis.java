
import java.sql.*;
import java.util.Scanner;

public class ProductInventoryAnalysis {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String user = "root";
        String pass = "_Araniyogi97";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            int choice;
            do {
                System.out.println("\n1. Low Stock Products");
                System.out.println("2. Total Inventory Value");
                System.out.println("3. Products by Category");
                System.out.println("4. Most Expensive Product");
                System.out.println("5. Sort Products by Price");
                System.out.println("6. Update Stock");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                String query;
                PreparedStatement ps;

                switch (choice) {
                    case 1:
                        query = "SELECT * FROM products WHERE quantity < ?";
                        ps = con.prepareStatement(query);
                        ps.setInt(1, 10);
                        break;

                    case 2:
                        query = "SELECT SUM(price * quantity) AS total_value FROM products";
                        ps = con.prepareStatement(query);
                        break;

                    case 3:
                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();
                        query = "SELECT * FROM products WHERE category=?";
                        ps = con.prepareStatement(query);
                        ps.setString(1, category);
                        break;

                    case 4:
                        query = "SELECT * FROM products ORDER BY price DESC LIMIT 1";
                        ps = con.prepareStatement(query);
                        break;

                    case 5:
                        query = "SELECT * FROM products ORDER BY price ASC";
                        ps = con.prepareStatement(query);
                        break;

                    case 6:
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter New Stock Quantity: ");
                        int quantity = sc.nextInt();

                        if (quantity < 0) {
                            System.out.println("Invalid quantity.");
                            break;
                        }

                        ps = con.prepareStatement(
                            "UPDATE products SET quantity=quantity+? WHERE product_id=?");
                        ps.setInt(1, quantity);
                        ps.setInt(2, id);
                        int rows = ps.executeUpdate();
                        System.out.println(rows > 0 ? "Stock updated." : "Product not found.");
                        ps.close();
                        continue;

                    case 7:
                        System.out.println("Inventory system closed.");
                        continue;

                    default:
                        System.out.println("Invalid choice.");
                        continue;
                }

                try (ResultSet rs = ps.executeQuery()) {
                    if (choice == 2) {
                        if (rs.next()) {
                            System.out.println("Total Inventory Value: Rs." +
                                rs.getDouble("total_value"));
                        }
                    } else {
                        while (rs.next()) {
                            System.out.println(rs.getInt("product_id") + " | " +
                                rs.getString("product_name") + " | " +
                                rs.getString("category") + " | Rs." +
                                rs.getDouble("price") + " | Quantity: " +
                                rs.getInt("quantity"));
                        }
                    }
                }
                ps.close();

            } while (choice != 7);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
