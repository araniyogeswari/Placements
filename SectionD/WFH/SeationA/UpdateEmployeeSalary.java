
import java.sql.*;
import java.util.Scanner;

public class UpdateEmployeeSalary {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "_Araniyogi97";

        String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = con.prepareStatement(query);
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            if (salary < 0) {
                System.out.println("Salary cannot be negative.");
                return;
            }

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee salary updated successfully.");
                System.out.println("Affected Rows: " + rows);
            } else {
                System.out.println("Employee ID not found or salary is unchanged.");
                System.out.println("Affected Rows: " + rows);
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
