
import java.sql.*;

public class DisplayEmployees {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "_Araniyogi97";

        String query = "SELECT * FROM employees";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("EMPLOYEE DETAILS");
            System.out.println("--------------------------------------------------");
            System.out.printf("%-12s %-15s %-15s %-12s %-10s%n",
                    "ID", "Name", "Designation", "Department", "Salary");
            System.out.println("--------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-12d %-15s %-15s %-12s %-10.2f%n",
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("designation"),
                        rs.getString("department"),
                        rs.getDouble("salary"));
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
