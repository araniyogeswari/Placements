class PasswordChecker {
    String password;
    String confirmPassword;
}

public class Task_4 {
    public static void main(String[] args) {

        PasswordChecker pc = new PasswordChecker();

        // Matching passwords
        pc.password = "Java@123";
        pc.confirmPassword = "Java@123";

        if (pc.password.equals(pc.confirmPassword)) {
            System.out.println("Password Matched");
        } else {
            System.out.println("Password Mismatch");
        }

        // Non-matching passwords
        pc.password = "Java@123";
        pc.confirmPassword = "Java@456";

        if (pc.password.equals(pc.confirmPassword)) {
            System.out.println("Password Matched");
        } else {
            System.out.println("Password Mismatch");
        }
    }
}