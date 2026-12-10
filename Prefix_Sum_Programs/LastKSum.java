import java.util.*;

public class LastKSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int k = sc.nextInt();
        if (k < 1 || k > n) {
            System.out.println("Invalid K");
        } else {
            int[] suffix = new int[n];
            suffix[n - 1] = arr[n - 1];
            for (int i = n - 2; i >= 0; i--)
                suffix[i] = suffix[i + 1] + arr[i];

            System.out.println("Sum: " + suffix[n - k]);
        }
        sc.close();
    }
}
