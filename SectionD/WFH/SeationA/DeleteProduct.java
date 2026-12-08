
import java.sql.*;
import java.util.Scanner;

public class DeleteProduct {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = "root";
        String password ="_Araniyogi97";

        String deleteQuery = "DELETE FROM products WHERE product_id = ?";
        String selectQuery = "SELECT * FROM products";

        try (
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = con.prepareStatement(deleteQuery);
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.print("Enter Product ID to Delete: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product deleted successfully.");
            } else {
                System.out.println("Product ID not found.");
            }

            System.out.println("Affected Rows: " + rows);

            try (
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(selectQuery)
            ) {
                System.out.println("\nREMAINING PRODUCT RECORDS");
                System.out.println("------------------------------------------------");

                if (!rs.isBeforeFirst()) {
                    System.out.println("No product records available.");
                }

                while (rs.next()) {
                    System.out.println("Product ID: " + rs.getInt("product_id"));
                    System.out.println("Product Name: " + rs.getString("product_name"));
                    System.out.println("Category: " + rs.getString("category"));
                    System.out.println("Price: " + rs.getDouble("price"));
                    System.out.println("Quantity: " + rs.getInt("quantity"));
                    System.out.println("------------------------------------------------");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
