import java.util.Scanner;

public class EmailValidator {
    static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty() || email.contains(" ")) return false;

        int at = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');

        if (at <= 0 || at != lastAt) return false;

        int dot = email.lastIndexOf('.');
        if (dot <= at + 1 || dot == email.length() - 1) return false;

        String local = email.substring(0, at);
        String domain = email.substring(at + 1, dot);
        String extension = email.substring(dot + 1);

        return !local.isEmpty()
                && !domain.isEmpty()
                && extension.length() >= 2
                && email.indexOf("..") == -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        if (isValidEmail(email)) System.out.println("Valid email address");
        else System.out.println("Invalid email address");

        sc.close();
    }
}
