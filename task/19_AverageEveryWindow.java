import java.util.*;
class AverageEveryWindow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextLong();
        if (k < 1 || k > n) return;
        long sum = 0;
        for (int i = 0; i < k; i++) sum += a[i];
        System.out.printf("%.2f", (double)sum/k);
        for (int i = k; i < n; i++) {
            sum += a[i] - a[i-k];
            System.out.printf(" %.2f", (double)sum/k);
        }
    }
}