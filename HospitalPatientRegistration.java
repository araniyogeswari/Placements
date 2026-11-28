*.import java.sql.*;
import java.util.Scanner;

public class HospitalPatientRegistration {

    static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        con = DriverManager.getConnection(URL, USER, PASSWORD);

        int choice;

        do {
            System.out.println("\n1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Search Patient by Disease");
            System.out.println("5. Update Assigned Doctor");
            System.out.println("6. Delete Patient");
            System.out.println("7. Display Patients by Doctor");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    displayPatients();
                    break;

                case 3:
                    searchById();
                    break;

                case 4:
                    searchByDisease();
                    break;

                case 5:
                    updateDoctor();
                    break;

                case 6:
                    deletePatient();
                    break;

                case 7:
                    displayByDoctor();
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

    static void registerPatient() throws Exception {

        String sql = "insert into patients values (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);
        ps.setString(4, disease);
        ps.setString(5, doctor);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Patient registered successfully");
        }

        ps.close();
    }

    static void displayPatients() throws Exception {

        String sql = "select * from patients";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                rs.getInt("patient_id") + " " +
                rs.getString("patient_name") + " " +
                rs.getInt("age") + " " +
                rs.getString("disease") + " " +
                rs.getString("doctor_name")
            );
        }

        rs.close();
        ps.close();
    }

    static void searchById() throws Exception {

        String sql = "select * from patients where patient_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("Patient ID: " + rs.getInt("patient_id"));
            System.out.println("Patient Name: " + rs.getString("patient_name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Disease: " + rs.getString("disease"));
            System.out.println("Doctor: " + rs.getString("doctor_name"));

        } else {
            System.out.println("Patient not found");
        }

        rs.close();
        ps.close();
    }

    static void searchByDisease() throws Exception {

        String sql = "select * from patients where disease = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter Disease Name: ");
        String disease = sc.nextLine();

        ps.setString(1, disease);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println(
                rs.getInt("patient_id") + " " +
                rs.getString("patient_name") + " " +
                rs.getInt("age") + " " +
                rs.getString("disease") + " " +
                rs.getString("doctor_name")
            );
        }

        if (!found) {
            System.out.println("No patients found");
        }

        rs.close();
        ps.close();
    }

    static void updateDoctor() throws Exception {

        String sql = "update patients set doctor_name = ? where patient_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter New Doctor Name: ");
        String doctor = sc.nextLine();

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        ps.setString(1, doctor);
        ps.setInt(2, id);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Doctor updated successfully");
        } else {
            System.out.println("Patient not found");
        }

        ps.close();
    }

    static void deletePatient() throws Exception {

        String sql = "delete from patients where patient_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Patient ID to delete: ");
        int id = sc.nextInt();

        ps.setInt(1, id);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Patient record deleted successfully");
        } else {
            System.out.println("Patient not found");
        }

        ps.close();
    }

    static void displayByDoctor() throws Exception {

        String sql = "select * from patients where doctor_name = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        ps.setString(1, doctor);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println(
                rs.getInt("patient_id") + " " +
                rs.getString("patient_name") + " " +
                rs.getInt("age") + " " +
                rs.getString("disease") + " " +
                rs.getString("doctor_name")
            );
        }

        if (!found) {
            System.out.println("No patients found for this doctor");
        }

        rs.close();
        ps.close();
    }
}
