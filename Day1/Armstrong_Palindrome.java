import java.util.Scanner;
public class Armstrong_Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp = n, rev = 0, sum = 0;
        while (temp > 0) {
            int d = temp % 10;
            rev = rev * 10 + d;
            sum += d * d * d;
            temp /= 10;
        }
        System.out.println(n == rev ? "Palindrome" : "Not Palindrome");
        System.out.println(n == sum ? "Armstrong" : "Not Armstrong");
        sc.close();
    }
}