class EmailValidation {
    String email;
}
public class Task_18 {
    public static void main(String[] args) {
        EmailValidation ev = new EmailValidation();
        ev.email = "student@gmail.com";
        if (!ev.email.isEmpty() &&
            ev.email.contains("@") &&
            ev.email.endsWith(".com") &&
            ev.email.startsWith("student")) {
            System.out.println("Valid Email");
        }
        else {
            System.out.println("Invalid Email");
        }
    }
}