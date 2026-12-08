
import java.sql.*;

public class StudentPerformanceAnalysis {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student_db";
        String user = "root";
        String pass = "_Araniyogi97";

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT COUNT(*) AS total, AVG(marks) AS average, " +
                "MAX(marks) AS highest, MIN(marks) AS lowest FROM students");

            if (rs.next()) {
                System.out.println("STUDENT PERFORMANCE SUMMARY");
                System.out.println("Total Students: " + rs.getInt("total"));

                if (rs.getObject("average") != null) {
                    System.out.println("Average Marks: " + rs.getDouble("average"));
                    System.out.println("Highest Marks: " + rs.getDouble("highest"));
                    System.out.println("Lowest Marks: " + rs.getDouble("lowest"));
                } else {
                    System.out.println("No student marks available.");
                }
            }
            rs.close();

            rs = st.executeQuery(
                "SELECT * FROM students WHERE marks > (SELECT AVG(marks) FROM students)");

            System.out.println("\nSTUDENTS ABOVE AVERAGE");
            while (rs.next()) {
                System.out.println(rs.getInt("student_id") + " | " +
                    rs.getString("student_name") + " | " +
                    rs.getString("department") + " | " +
                    rs.getDouble("marks"));
            }
            rs.close();

            rs = st.executeQuery(
                "SELECT department, COUNT(*) AS total FROM students GROUP BY department");

            System.out.println("\nDEPARTMENT-WISE STUDENT COUNT");
            while (rs.next()) {
                System.out.println(rs.getString("department") +
                    " : " + rs.getInt("total"));
            }
            rs.close();

            rs = st.executeQuery(
                "SELECT department, AVG(marks) AS average_marks " +
                "FROM students GROUP BY department");

            System.out.println("\nDEPARTMENT-WISE AVERAGE MARKS");
            while (rs.next()) {
                System.out.println(rs.getString("department") +
                    " : " + rs.getDouble("average_marks"));
            }
            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
