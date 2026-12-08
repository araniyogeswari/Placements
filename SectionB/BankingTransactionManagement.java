
import java.sql.*;
import java.util.Scanner;

public class BankingTransactionManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bank_db";
        String user = "root";
        String pass = "_Araniyogi97";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            int choice;
            do {
                System.out.println("\n1.Create Account\n2.Display Accounts");
                System.out.println("3.Search Account\n4.Deposit\n5.Withdraw\n6.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Account Holder: ");
                        String name = sc.nextLine();
                        System.out.print("Account Number: ");
                        String number = sc.nextLine();
                        System.out.print("Initial Balance: ");
                        double balance = sc.nextDouble();

                        if (balance < 0) {
                            System.out.println("Invalid balance.");
                            break;
                        }

                        PreparedStatement insert = con.prepareStatement(
                            "INSERT INTO accounts(account_holder,account_number,balance) VALUES(?,?,?)");
                        insert.setString(1, name);
                        insert.setString(2, number);
                        insert.setDouble(3, balance);
                        System.out.println(insert.executeUpdate() > 0 ? "Account created." : "Creation failed.");
                        insert.close();
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM accounts");
                        while (rs.next()) {
                            System.out.println(rs.getInt("account_id") + " | " +
                                rs.getString("account_holder") + " | " +
                                rs.getString("account_number") + " | " +
                                rs.getBigDecimal("balance"));
                        }
                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Account Number: ");
                        number = sc.nextLine();
                        PreparedStatement search = con.prepareStatement(
                            "SELECT * FROM accounts WHERE account_number=?");
                        search.setString(1, number);
                        ResultSet result = search.executeQuery();
                        if (result.next()) {
                            System.out.println("Account ID: " + result.getInt("account_id"));
                            System.out.println("Holder: " + result.getString("account_holder"));
                            System.out.println("Number: " + result.getString("account_number"));
                            System.out.println("Balance: " + result.getBigDecimal("balance"));
                        } else {
                            System.out.println("Account not found.");
                        }
                        result.close();
                        search.close();
                        break;

                    case 4:
                    case 5:
                        System.out.print("Account Number: ");
                        number = sc.nextLine();
                        System.out.print("Amount: ");
                        double amount = sc.nextDouble();

                        if (amount <= 0) {
                            System.out.println("Enter a valid amount.");
                            break;
                        }

                        String sql = choice == 4
                            ? "UPDATE accounts SET balance=balance+? WHERE account_number=?"
                            : "UPDATE accounts SET balance=balance-? WHERE account_number=? AND balance>=?";

                        PreparedStatement transaction = con.prepareStatement(sql);
                        transaction.setDouble(1, amount);
                        transaction.setString(2, number);

                        if (choice == 5) {
                            transaction.setDouble(3, amount);
                        }

                        int rows = transaction.executeUpdate();

                        if (rows > 0) {
                            System.out.println(choice == 4 ? "Amount deposited." : "Amount withdrawn.");
                        } else if (choice == 5) {
                            System.out.println("Account not found or insufficient balance.");
                        } else {
                            System.out.println("Account not found.");
                        }
                        transaction.close();
                        break;

                    case 6:
                        System.out.println("Banking system closed.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != 6);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
