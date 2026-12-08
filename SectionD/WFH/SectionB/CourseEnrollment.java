
import java.sql.*;
import java.util.Scanner;

public class CourseEnrollment {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/course_db";
        String user = "root";
        String pass = "_Araniyogi97";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            int choice;
            do {
                System.out.println("\n1.Insert Enrollment\n2.Display Enrollments");
                System.out.println("3.Search by Email\n4.Update Amount Paid");
                System.out.println("5.Delete Enrollment\n6.Pending Fees\n7.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Student Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Course Name: ");
                        String course = sc.nextLine();
                        System.out.print("Course Fee: ");
                        double fee = sc.nextDouble();
                        System.out.print("Amount Paid: ");
                        double paid = sc.nextDouble();

                        if (fee < 0 || paid < 0 || paid > fee) {
                            System.out.println("Invalid fee or payment amount.");
                            break;
                        }

                        String status = paid >= fee ? "Paid" : "Pending";
                        PreparedStatement insert = con.prepareStatement(
                            "INSERT INTO enrollments(student_name,email,course_name,course_fee,amount_paid,status) VALUES(?,?,?,?,?,?)");
                        insert.setString(1, name);
                        insert.setString(2, email);
                        insert.setString(3, course);
                        insert.setDouble(4, fee);
                        insert.setDouble(5, paid);
                        insert.setString(6, status);
                        System.out.println(insert.executeUpdate() > 0 ? "Enrollment successful." : "Insertion failed.");
                        insert.close();
                        break;

                    case 2:
                    case 6:
                        String query = choice == 2 ? "SELECT * FROM enrollments" :
                            "SELECT * FROM enrollments WHERE amount_paid < course_fee";
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(query);
                        while (rs.next()) {
                            System.out.println(rs.getInt("enrollment_id") + " | " +
                                rs.getString("student_name") + " | " +
                                rs.getString("email") + " | " +
                                rs.getString("course_name") + " | " +
                                rs.getDouble("course_fee") + " | " +
                                rs.getDouble("amount_paid") + " | " +
                                rs.getString("status"));
                        }
                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter Email: ");
                        email = sc.nextLine();
                        PreparedStatement search = con.prepareStatement(
                            "SELECT * FROM enrollments WHERE email=?");
                        search.setString(1, email);
                        ResultSet result = search.executeQuery();
                        if (result.next()) {
                            System.out.println("Enrollment ID: " + result.getInt("enrollment_id"));
                            System.out.println("Student: " + result.getString("student_name"));
                            System.out.println("Course: " + result.getString("course_name"));
                            System.out.println("Fee: " + result.getDouble("course_fee"));
                            System.out.println("Paid: " + result.getDouble("amount_paid"));
                            System.out.println("Status: " + result.getString("status"));
                        } else {
                            System.out.println("Enrollment not found.");
                        }
                        result.close();
                        search.close();
                        break;

                    case 4:
                        System.out.print("Enrollment ID: ");
                        int id = sc.nextInt();
                        System.out.print("New Amount Paid: ");
                        paid = sc.nextDouble();
                        PreparedStatement update = con.prepareStatement(
                            "UPDATE enrollments SET amount_paid=?, status=IF(? >= course_fee,'Paid','Pending') WHERE enrollment_id=? AND ? >= 0 AND ? <= course_fee");
                        update.setDouble(1, paid);
                        update.setDouble(2, paid);
                        update.setInt(3, id);
                        update.setDouble(4, paid);
                        update.setDouble(5, paid);
                        int rows = update.executeUpdate();
                        System.out.println(rows > 0 ? "Payment updated." : "Invalid ID or payment amount.");
                        update.close();
                        break;

                    case 5:
                        System.out.print("Enrollment ID: ");
                        id = sc.nextInt();
                        PreparedStatement delete = con.prepareStatement(
                            "DELETE FROM enrollments WHERE enrollment_id=?");
                        delete.setInt(1, id);
                        System.out.println(delete.executeUpdate() > 0 ? "Enrollment deleted." : "Enrollment not found.");
                        delete.close();
                        break;

                    case 7:
                        System.out.println("Enrollment system closed.");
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
