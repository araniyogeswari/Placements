class InputValidator {
    String userInput;
}

public class Task_13 {
    public static void main(String[] args) {

        InputValidator iv = new InputValidator();

        iv.userInput = " ";

        if (iv.userInput.isBlank()) {
            System.out.println("Invalid Input");
        }
        else {
            System.out.println("Valid Input");
        }
    }
}