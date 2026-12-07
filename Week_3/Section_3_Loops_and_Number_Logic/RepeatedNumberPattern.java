import java.util.Scanner;

public class RepeatedNumberPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        String number = sc.next();

        boolean valid = number.matches("[0-9]+");
        if (!valid) {
            System.out.println("Invalid input.");
        } else {
            for (int i = 0; i < number.length(); i++) {
                for (int j = 0; j <= i; j++) {
                    System.out.print(number.charAt(i));
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
