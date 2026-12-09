import java.util.Scanner;
public class MaximumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        if (n < 2) {
            System.out.println("Not enough elements");
            sc.close();
            return;
        }
        long maxDifference = Long.MIN_VALUE;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                long difference = (long) arr[j] - arr[i];
                if (difference > maxDifference)
                    maxDifference = difference;
            }
        }
        System.out.println("Maximum Difference: " + maxDifference);
        sc.close();
    }
}