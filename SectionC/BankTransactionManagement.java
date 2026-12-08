
import java.sql.*;
import java.util.Scanner;
import java.math.BigDecimal;

public class BankTransactionManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bank_db";
        String user = "root";
        String pass = "_Araniyogi97";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Sender Account Number: ");
            String sender = sc.nextLine();

            System.out.print("Enter Receiver Account Number: ");
            String receiver = sc.nextLine();

            System.out.print("Enter Transfer Amount: ");
            BigDecimal amount = sc.nextBigDecimal();

            if (sender.equals(receiver) || amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Invalid transaction details.");
                return;
            }

            con.setAutoCommit(false);

            try {
                String select = "SELECT balance FROM accounts WHERE account_number=? FOR UPDATE";

                PreparedStatement ps = con.prepareStatement(select);
                ps.setString(1, sender);
                ResultSet rs = ps.executeQuery();

                if (!rs.next()) {
                    throw new SQLException("Sender account not found.");
                }

                BigDecimal senderBalance = rs.getBigDecimal("balance");
                rs.close();
                ps.close();

                ps = con.prepareStatement(select);
                ps.setString(1, receiver);
                rs = ps.executeQuery();

                if (!rs.next()) {
                    throw new SQLException("Receiver account not found.");
                }

                rs.close();
                ps.close();

                if (senderBalance.compareTo(amount) < 0) {
                    throw new SQLException("Insufficient balance.");
                }

                String debit = "UPDATE accounts SET balance=balance-? WHERE account_number=? AND balance>=?";

                ps = con.prepareStatement(debit);
                ps.setBigDecimal(1, amount);
                ps.setString(2, sender);
                ps.setBigDecimal(3, amount);

                if (ps.executeUpdate() != 1) {
                    throw new SQLException("Sender balance update failed.");
                }
                ps.close();

                String credit = "UPDATE accounts SET balance=balance+? WHERE account_number=?";

                ps = con.prepareStatement(credit);
                ps.setBigDecimal(1, amount);
                ps.setString(2, receiver);

                if (ps.executeUpdate() != 1) {
                    throw new SQLException("Receiver balance update failed.");
                }
                ps.close();

                con.commit();

                System.out.println("Transaction successful.");
                System.out.println("Transferred Amount: Rs." + amount);

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Transaction failed.");
                System.out.println("Reason: " + e.getMessage());
                System.out.println("Transaction rolled back.");
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
