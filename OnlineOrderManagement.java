import java.sql.*;
import java.util.Scanner;
public class OnlineOrderManagement {
    static final String URL = "jdbc:mysql://localhost:3306/online_order_db";
    static final String USER = "root";
    static final String PASSWORD = "_Araniyogi97";
    static Connection con;
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        con = DriverManager.getConnection(URL, USER, PASSWORD);
        int choice;
        do {
            System.out.println("\n1. Insert Order");
            System.out.println("2. Display All Orders");
            System.out.println("3. Search Order by ID");
            System.out.println("4. Search Orders by Customer");
            System.out.println("5. Update Order Status");
            System.out.println("6. Display Pending Orders");
            System.out.println("7. Delete Cancelled Order");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    insertOrder();
                    break;
                case 2:
                    displayOrders();
                    break;
                case 3:
                    searchById();
                    break;
                case 4:
                    searchByCustomer();
                    break;
                case 5:
                    updateStatus();
                    break;
                case 6:
                    displayPending();
                    break;
                case 7:
                    deleteOrder();
                    break;
                case 8:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 8);
        con.close();
        sc.close();
    }
    static void insertOrder() throws Exception {
        String sql = "insert into orders values (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        System.out.print("Enter Order ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Product Name: ");
        String product = sc.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        System.out.print("Enter Total Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Order Status: ");
        String status = sc.nextLine();
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, product);
        ps.setInt(4, quantity);
        ps.setDouble(5, amount);
        ps.setString(6, status);
        int result = ps.executeUpdate();
        if (result > 0) {
            System.out.println("Order inserted successfully");
        }
        ps.close();
    }
    static void displayOrders() throws Exception {
        String sql = "select * from orders";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            System.out.println(
                rs.getInt("order_id") + " " +
                rs.getString("customer_name") + " " +
                rs.getString("product_name") + " " +
                rs.getInt("quantity") + " " +
                rs.getDouble("total_amount") + " " +
                rs.getString("order_status")
            );
        }
        rs.close();
        st.close();
    }
    static void searchById() throws Exception {
        String sql = "select * from orders where order_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        System.out.print("Enter Order ID: ");
        int id = sc.nextInt();
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            System.out.println("Customer: " + rs.getString("customer_name"));
            System.out.println("Product: " + rs.getString("product_name"));
            System.out.println("Quantity: " + rs.getInt("quantity"));
            System.out.println("Amount: " + rs.getDouble("total_amount"));
            System.out.println("Status: " + rs.getString("order_status"));
        } else {
            System.out.println("Order not found");
        }
        rs.close();
        ps.close();
    }
    static void searchByCustomer() throws Exception {
        String sql = "select * from orders where customer_name = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        sc.nextLine();
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        ps.setString(1, name);
        ResultSet rs = ps.executeQuery();
        boolean found = false;
        while (rs.next()) {
            found = true;
            System.out.println(
                rs.getInt("order_id") + " " +
                rs.getString("product_name") + " " +
                rs.getDouble("total_amount") + " " +
                rs.getString("order_status")
            );
        }
        if (!found) {
            System.out.println("No orders found");
        }
        rs.close();
        ps.close();
    }
    static void updateStatus() throws Exception {
        String sql = "update orders set order_status = ? where order_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        System.out.print("Enter Order ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter New Status: ");
        String status = sc.nextLine();
        ps.setString(1, status);
        ps.setInt(2, id);
        int result = ps.executeUpdate();
        if (result > 0) {
            System.out.println("Order status updated successfully");
        } else {
            System.out.println("Order not found");
        }
        ps.close();
    }
    static void displayPending() throws Exception {
        String sql = "select * from orders where order_status = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "Pending");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.println(
                rs.getInt("order_id") + " " +
                rs.getString("customer_name") + " " +
                rs.getString("product_name") + " " +
                rs.getString("order_status")
            );
        }
        rs.close();
        ps.close();
    }
    static void deleteOrder() throws Exception {
        String sql = "delete from orders where order_id = ? and order_status = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        System.out.print("Enter Cancelled Order ID: ");
        int id = sc.nextInt();
        ps.setInt(1, id);
        ps.setString(2, "Cancelled");
        int result = ps.executeUpdate();
        if (result > 0) {
            System.out.println("Cancelled order deleted successfully");
        } else {
            System.out.println("Cancelled order not found");
        }
        ps.close();
    }
}