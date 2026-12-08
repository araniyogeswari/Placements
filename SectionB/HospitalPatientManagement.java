
import java.sql.*;
import java.util.Scanner;

public class HospitalPatientManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String user = "root";
        String pass = "_Araniyogi97";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            int choice;
            do {
                System.out.println("\n1.Register Patient\n2.Display Patients");
                System.out.println("3.Search Patient\n4.Update Doctor and Fee");
                System.out.println("5.Delete Patient\n6.Search by Doctor\n7.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Patient Name: ");
                        String name = sc.nextLine();
                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Disease: ");
                        String disease = sc.nextLine();
                        System.out.print("Doctor Name: ");
                        String doctor = sc.nextLine();
                        System.out.print("Consultation Fee: ");
                        double fee = sc.nextDouble();

                        PreparedStatement insert = con.prepareStatement(
                            "INSERT INTO patients(patient_name,age,disease,doctor_name,consultation_fee) VALUES(?,?,?,?,?)");
                        insert.setString(1, name);
                        insert.setInt(2, age);
                        insert.setString(3, disease);
                        insert.setString(4, doctor);
                        insert.setDouble(5, fee);
                        System.out.println(insert.executeUpdate() > 0 ? "Patient registered." : "Registration failed.");
                        insert.close();
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM patients");
                        while (rs.next()) {
                            System.out.println(rs.getInt("patient_id") + " | " +
                                rs.getString("patient_name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("disease") + " | " +
                                rs.getString("doctor_name") + " | " +
                                rs.getDouble("consultation_fee"));
                        }
                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();
                        PreparedStatement search = con.prepareStatement(
                            "SELECT * FROM patients WHERE patient_id=?");
                        search.setInt(1, id);
                        ResultSet result = search.executeQuery();
                        if (result.next()) {
                            System.out.println("ID: " + result.getInt("patient_id"));
                            System.out.println("Name: " + result.getString("patient_name"));
                            System.out.println("Age: " + result.getInt("age"));
                            System.out.println("Disease: " + result.getString("disease"));
                            System.out.println("Doctor: " + result.getString("doctor_name"));
                            System.out.println("Fee: " + result.getDouble("consultation_fee"));
                        } else {
                            System.out.println("Patient not found.");
                        }
                        result.close();
                        search.close();
                        break;

                    case 4:
                        System.out.print("Patient ID: ");
                        id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Doctor Name: ");
                        doctor = sc.nextLine();
                        System.out.print("New Consultation Fee: ");
                        fee = sc.nextDouble();
                        PreparedStatement update = con.prepareStatement(
                            "UPDATE patients SET doctor_name=?,consultation_fee=? WHERE patient_id=?");
                        update.setString(1, doctor);
                        update.setDouble(2, fee);
                        update.setInt(3, id);
                        System.out.println(update.executeUpdate() > 0 ? "Patient updated." : "Patient not found.");
                        update.close();
                        break;

                    case 5:
                        System.out.print("Patient ID: ");
                        id = sc.nextInt();
                        PreparedStatement delete = con.prepareStatement(
                            "DELETE FROM patients WHERE patient_id=?");
                        delete.setInt(1, id);
                        System.out.println(delete.executeUpdate() > 0 ? "Patient deleted." : "Patient not found.");
                        delete.close();
                        break;

                    case 6:
                        System.out.print("Enter Doctor Name: ");
                        doctor = sc.nextLine();
                        PreparedStatement byDoctor = con.prepareStatement(
                            "SELECT * FROM patients WHERE doctor_name=?");
                        byDoctor.setString(1, doctor);
                        ResultSet patients = byDoctor.executeQuery();
                        while (patients.next()) {
                            System.out.println(patients.getInt("patient_id") + " | " +
                                patients.getString("patient_name") + " | " +
                                patients.getString("disease") + " | " +
                                patients.getDouble("consultation_fee"));
                        }
                        patients.close();
                        byDoctor.close();
                        break;

                    case 7:
                        System.out.println("Hospital system closed.");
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
