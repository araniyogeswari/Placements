
import java.sql.*;
import java.util.Scanner;

public class EmployeeDepartmentFiltering {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String pass = "_Araniyogi97";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            int choice;
            do {
                System.out.println("\n1. Employees by Department");
                System.out.println("2. Salary Above 40000");
                System.out.println("3. Salary Between 30000 and 60000");
                System.out.println("4. Sort Employees by Salary");
                System.out.println("5. Top 5 Highest Paid Employees");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                String query = "";
                PreparedStatement ps;

                switch (choice) {
                    case 1:
                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();
                        query = "SELECT * FROM employees WHERE department=?";
                        ps = con.prepareStatement(query);
                        ps.setString(1, department);
                        break;

                    case 2:
                        query = "SELECT * FROM employees WHERE salary > ?";
                        ps = con.prepareStatement(query);
                        ps.setDouble(1, 40000);
                        break;

                    case 3:
                        query = "SELECT * FROM employees WHERE salary BETWEEN ? AND ?";
                        ps = con.prepareStatement(query);
                        ps.setDouble(1, 30000);
                        ps.setDouble(2, 60000);
                        break;

                    case 4:
                        query = "SELECT * FROM employees ORDER BY salary ASC";
                        ps = con.prepareStatement(query);
                        break;

                    case 5:
                        query = "SELECT * FROM employees ORDER BY salary DESC LIMIT 5";
                        ps = con.prepareStatement(query);
                        break;

                    case 6:
                        System.out.println("Program closed.");
                        continue;

                    default:
                        System.out.println("Invalid choice.");
                        continue;
                }

                try (ResultSet rs = ps.executeQuery()) {
                    System.out.println("\nEMPLOYEE DETAILS");
                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("employee_id") + " | " +
                            rs.getString("employee_name") + " | " +
                            rs.getString("designation") + " | " +
                            rs.getString("department") + " | Rs." +
                            rs.getDouble("salary"));
                    }
                }
                ps.close();

            } while (choice != 6);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
