import java.util.Scanner;
public class Swap_Two_Numbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
System.out.println("Enter two numbers to swap:");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println(a + " " + b);
        scanner.close();
    }
}