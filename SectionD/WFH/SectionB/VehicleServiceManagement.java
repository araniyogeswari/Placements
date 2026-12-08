
import java.sql.*;
import java.util.Scanner;

public class VehicleServiceManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/vehicle_db";
        String user = "root";
        String pass = "_Araniyogi97";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            int choice;
            do {
                System.out.println("\n1.Register Service\n2.Display Services");
                System.out.println("3.Search Vehicle\n4.Update Status");
                System.out.println("5.Update Charges\n6.Delete Completed Services\n7.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Customer Name: ");
                        String name = sc.nextLine();
                        System.out.print("Vehicle Number: ");
                        String number = sc.nextLine();
                        System.out.print("Vehicle Model: ");
                        String model = sc.nextLine();
                        System.out.print("Service Type: ");
                        String type = sc.nextLine();
                        System.out.print("Service Charge: ");
                        double charge = sc.nextDouble();
                        sc.nextLine();

                        if (charge < 0) {
                            System.out.println("Invalid service charge.");
                            break;
                        }

                        PreparedStatement insert = con.prepareStatement(
                            "INSERT INTO vehicle_services(customer_name,vehicle_number,vehicle_model,service_type,service_charge,service_status) VALUES(?,?,?,?,?,?)");
                        insert.setString(1, name);
                        insert.setString(2, number);
                        insert.setString(3, model);
                        insert.setString(4, type);
                        insert.setDouble(5, charge);
                        insert.setString(6, "Pending");
                        System.out.println(insert.executeUpdate() > 0 ? "Service registered." : "Registration failed.");
                        insert.close();
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM vehicle_services");
                        while (rs.next()) {
                            System.out.println(rs.getInt("service_id") + " | " +
                                rs.getString("customer_name") + " | " +
                                rs.getString("vehicle_number") + " | " +
                                rs.getString("vehicle_model") + " | " +
                                rs.getString("service_type") + " | " +
                                rs.getDouble("service_charge") + " | " +
                                rs.getString("service_status"));
                        }
                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter Vehicle Number: ");
                        number = sc.nextLine();
                        PreparedStatement search = con.prepareStatement(
                            "SELECT * FROM vehicle_services WHERE vehicle_number=?");
                        search.setString(1, number);
                        ResultSet result = search.executeQuery();
                        if (result.next()) {
                            System.out.println("Service ID: " + result.getInt("service_id"));
                            System.out.println("Customer: " + result.getString("customer_name"));
                            System.out.println("Vehicle: " + result.getString("vehicle_number"));
                            System.out.println("Model: " + result.getString("vehicle_model"));
                            System.out.println("Service Type: " + result.getString("service_type"));
                            System.out.println("Charge: " + result.getDouble("service_charge"));
                            System.out.println("Status: " + result.getString("service_status"));
                        } else {
                            System.out.println("Vehicle service record not found.");
                        }
                        result.close();
                        search.close();
                        break;

                    case 4:
                        System.out.print("Service ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Status: ");
                        String status = sc.nextLine();
                        PreparedStatement update = con.prepareStatement(
                            "UPDATE vehicle_services SET service_status=? WHERE service_id=?");
                        update.setString(1, status);
                        update.setInt(2, id);
                        System.out.println(update.executeUpdate() > 0 ? "Service status updated." : "Service not found.");
                        update.close();
                        break;

                    case 5:
                        System.out.print("Service ID: ");
                        id = sc.nextInt();
                        System.out.print("New Service Charge: ");
                        charge = sc.nextDouble();

                        if (charge < 0) {
                            System.out.println("Invalid service charge.");
                            break;
                        }

                        PreparedStatement updateCharge = con.prepareStatement(
                            "UPDATE vehicle_services SET service_charge=? WHERE service_id=?");
                        updateCharge.setDouble(1, charge);
                        updateCharge.setInt(2, id);
                        System.out.println(updateCharge.executeUpdate() > 0 ? "Service charge updated." : "Service not found.");
                        updateCharge.close();
                        break;

                    case 6:
                        PreparedStatement delete = con.prepareStatement(
                            "DELETE FROM vehicle_services WHERE service_status='Completed'");
                        int rows = delete.executeUpdate();
                        System.out.println("Completed service records deleted: " + rows);
                        delete.close();
                        break;

                    case 7:
                        System.out.println("Vehicle service system closed.");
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
