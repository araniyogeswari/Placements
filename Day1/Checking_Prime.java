import java.util.Scanner;
public class Checking_Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean prime = true;
        if (n <= 1) prime = false;
        for (int i = 2; i <= Math.sqrt(n) && prime; i++) {
            if (n % i == 0)
                prime = false;
        }
        if (prime)
            System.out.println(n + " is Prime");
        else
            System.out.println(n + " is Not Prime");
        sc.close();
    }
}