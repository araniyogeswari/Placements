
import java.sql.*;
import java.util.Scanner;

public class StudentAttendanceManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college_attendance",
                "root",
                "password"
            );

            int choice;

            do {
                System.out.println("\n===== Student Attendance Management =====");
                System.out.println("1. Insert Attendance Details");
                System.out.println("2. Display All Attendance Records");
                System.out.println("3. Search Attendance by Student ID");
                System.out.println("4. Calculate Attendance Percentage");
                System.out.println("5. Update Attendance");
                System.out.println("6. Display Students Below 75%");
                System.out.println("7. Display Students Above 90%");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Attendance ID: ");
                        int aid = sc.nextInt();

                        System.out.print("Enter Student ID: ");
                        int sid = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Total Classes: ");
                        int total = sc.nextInt();

                        System.out.print("Enter Attended Classes: ");
                        int attended = sc.nextInt();

                        double percentage =
                            (attended * 100.0) / total;

                        String insertQuery =
                            "insert into attendance values (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setInt(1, aid);
                        ps1.setInt(2, sid);
                        ps1.setString(3, name);
                        ps1.setInt(4, total);
                        ps1.setInt(5, attended);
                        ps1.setDouble(6, percentage);

                        int inserted = ps1.executeUpdate();

                        if (inserted > 0) {
                            System.out.println("Attendance inserted successfully.");
                            System.out.println("Attendance Percentage: " +
                                percentage + "%");
                        }

                        break;

                    case 2:
                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(
                            "select * from attendance"
                        );

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("attendance_id") + " " +
                                rs.getInt("student_id") + " " +
                                rs.getString("student_name") + " " +
                                rs.getInt("total_classes") + " " +
                                rs.getInt("attended_classes") + " " +
                                rs.getDouble("attendance_percentage") + "%"
                            );
                        }

                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery =
                            "select * from attendance where student_id = ?";

                        PreparedStatement ps2 =
                            con.prepareStatement(searchQuery);

                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Student ID: " +
                                rs2.getInt("student_id"));
                            System.out.println("Student Name: " +
                                rs2.getString("student_name"));
                            System.out.println("Total Classes: " +
                                rs2.getInt("total_classes"));
                            System.out.println("Attended Classes: " +
                                rs2.getInt("attended_classes"));
                            System.out.println("Attendance Percentage: " +
                                rs2.getDouble("attendance_percentage") + "%");
                        } else {
                            System.out.println("Student record not found.");
                        }

                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        int calculateId = sc.nextInt();

                        String calculateQuery =
                            "select student_name, total_classes, attended_classes " +
                            "from attendance where student_id = ?";

                        PreparedStatement ps3 =
                            con.prepareStatement(calculateQuery);

                        ps3.setInt(1, calculateId);

                        ResultSet rs3 = ps3.executeQuery();

                        if (rs3.next()) {
                            int totalClasses =
                                rs3.getInt("total_classes");

                            int attendedClasses =
                                rs3.getInt("attended_classes");

                            double result =
                                (attendedClasses * 100.0) / totalClasses;

                            System.out.println("Student Name: " +
                                rs3.getString("student_name"));

                            System.out.println("Attendance Percentage: " +
                                result + "%");
                        } else {
                            System.out.println("Student record not found.");
                        }

                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();

                        String updateQuery =
                            "update attendance set total_classes = total_classes + 1, " +
                            "attended_classes = attended_classes + 1, " +
                            "attendance_percentage = " +
                            "(attended_classes + 1) * 100.0 / (total_classes + 1) " +
                            "where student_id = ?";

                        PreparedStatement ps4 =
                            con.prepareStatement(updateQuery);

                        ps4.setInt(1, updateId);

                        int updated = ps4.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Attendance updated successfully.");
                        } else {
                            System.out.println("Student record not found.");
                        }

                        break;

                    case 6:
                        String belowQuery =
                            "select * from attendance " +
                            "where attendance_percentage < 75";

                        Statement st2 = con.createStatement();

                        ResultSet rs4 =
                            st2.executeQuery(belowQuery);

                        boolean foundBelow = false;

                        while (rs4.next()) {
                            foundBelow = true;

                            System.out.println(
                                rs4.getInt("student_id") + " " +
                                rs4.getString("student_name") + " " +
                                rs4.getDouble("attendance_percentage") + "%"
                            );
                        }

                        if (!foundBelow) {
                            System.out.println("No students below 75%.");
                        }

                        break;

                    case 7:
                        String aboveQuery =
                            "select * from attendance " +
                            "where attendance_percentage > 90";

                        Statement st3 = con.createStatement();

                        ResultSet rs5 =
                            st3.executeQuery(aboveQuery);

                        boolean foundAbove = false;

                        while (rs5.next()) {
                            foundAbove = true;

                            System.out.println(
                                rs5.getInt("student_id") + " " +
                                rs5.getString("student_name") + " " +
                                rs5.getDouble("attendance_percentage") + "%"
                            );
                        }

                        if (!foundAbove) {
                            System.out.println("No students above 90%.");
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
