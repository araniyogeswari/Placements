class TextConverter {
    String message;
}

public class Task_3 {
    public static void main(String[] args) {

        TextConverter tx = new TextConverter();

        tx.message = "Welcome to java Programming";

        System.out.println("Uppercase: " + tx.message.toUpperCase());

        System.out.println("Lowercase: " + tx.message.toLowerCase());
    }
}