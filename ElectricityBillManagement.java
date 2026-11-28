import java.sql.*;
import java.util.Scanner;
public class ElectricityBillManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/electricity",
                "root",
                "_Araniyogi97"
            );

            int choice;

            do {
                System.out.println("\n===== Electricity Bill Management =====");
                System.out.println("1. Insert Electricity Bill");
                System.out.println("2. Display All Bills");
                System.out.println("3. Search Bill by ID");
                System.out.println("4. Display Unpaid Bills");
                System.out.println("5. Display Customers Consuming More Than 200 Units");
                System.out.println("6. Update Payment Status");
                System.out.println("7. Total Amount of Unpaid Bills");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Bill ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Units Consumed: ");
                        int units = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();

                        sc.nextLine();

                        System.out.print("Enter Payment Status (Paid/Unpaid): ");
                        String status = sc.nextLine();

                        String insertQuery =
                            "insert into electricity_bills values (?, ?, ?, ?, ?)";

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setInt(3, units);
                        ps1.setDouble(4, amount);
                        ps1.setString(5, status);

                        int result = ps1.executeUpdate();

                        if (result > 0) {
                            System.out.println("Bill inserted successfully.");
                        }

                        break;

                    case 2:
                        String selectQuery =
                            "select * from electricity_bills";

                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(selectQuery);

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("bill_id") + " " +
                                rs.getString("customer_name") + " " +
                                rs.getInt("units_consumed") + " " +
                                rs.getDouble("amount") + " " +
                                rs.getString("payment_status")
                            );
                        }

                        break;

                    case 3:
                        System.out.print("Enter Bill ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery =
                            "select * from electricity_bills where bill_id = ?";

                        PreparedStatement ps2 =
                            con.prepareStatement(searchQuery);

                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Bill ID: " +
                                rs2.getInt("bill_id"));
                            System.out.println("Customer Name: " +
                                rs2.getString("customer_name"));
                            System.out.println("Units Consumed: " +
                                rs2.getInt("units_consumed"));
                            System.out.println("Amount: " +
                                rs2.getDouble("amount"));
                            System.out.println("Payment Status: " +
                                rs2.getString("payment_status"));
                        } else {
                            System.out.println("Bill not found.");
                        }

                        break;

                    case 4:
                        String unpaidQuery =
                            "select * from electricity_bills where payment_status = 'Unpaid'";

                        Statement st2 = con.createStatement();

                        ResultSet rs3 = st2.executeQuery(unpaidQuery);

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("bill_id") + " " +
                                rs3.getString("customer_name") + " " +
                                rs3.getDouble("amount") + " " +
                                rs3.getString("payment_status")
                            );
                        }

                        break;

                    case 5:
                        String unitsQuery =
                            "select * from electricity_bills where units_consumed > 200";

                        Statement st3 = con.createStatement();

                        ResultSet rs4 = st3.executeQuery(unitsQuery);

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("bill_id") + " " +
                                rs4.getString("customer_name") + " " +
                                rs4.getInt("units_consumed")
                            );
                        }

                        break;

                    case 6:
                        System.out.print("Enter Bill ID to update: ");
                        int updateId = sc.nextInt();

                        String updateQuery =
                            "update electricity_bills set payment_status = 'Paid' where bill_id = ?";

                        PreparedStatement ps3 =
                            con.prepareStatement(updateQuery);

                        ps3.setInt(1, updateId);

                        int updated = ps3.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Payment status updated successfully.");
                        } else {
                            System.out.println("Bill ID not found.");
                        }

                        break;

                    case 7:
                        String totalQuery =
                            "select sum(amount) as total from electricity_bills where payment_status = 'Unpaid'";

                        Statement st4 = con.createStatement();

                        ResultSet rs5 = st4.executeQuery(totalQuery);

                        if (rs5.next()) {
                            System.out.println("Total Unpaid Amount: " +
                                rs5.getDouble("total"));
                        }

                        break;

                    case 8:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 8);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
