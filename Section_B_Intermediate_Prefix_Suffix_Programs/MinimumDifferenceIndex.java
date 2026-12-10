import java.util.*;

public class MinimumDifferenceIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int total = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }

        int left = 0;
        long minDiff = Long.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < n; i++) {
            long right = (long) total - left - arr[i];
            long diff = Math.abs((long) left - right);

            if (diff < minDiff) {
                minDiff = diff;
                index = i;
            }
            left += arr[i];
        }

        System.out.println("Index: " + index);
        System.out.println("Minimum Difference: " + minDiff);
        sc.close();
    }
}
