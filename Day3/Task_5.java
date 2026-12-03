class UsernameValidator {
    String username;
    String enteredUsername;
}

public class Task_5 {
    public static void main(String[] args) {

        UsernameValidator uv = new UsernameValidator();

        uv.username = "Admin";
        uv.enteredUsername = "ADMIN";

        if (uv.username.equalsIgnoreCase(uv.enteredUsername)) {
            System.out.println("Valid Username");
        } else {
            System.out.println("Invalid Username");
        }
    }
}