import java.util.*;

public class PrefixAtIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int k = sc.nextInt();
        if (k < 0 || k >= n) {
            System.out.println("Invalid index");
        } else {
            int sum = 0;
            for (int i = 0; i <= k; i++) sum += arr[i];
            System.out.println("Prefix Sum: " + sum);
        }
        sc.close();
    }
}
