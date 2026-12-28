import java.util.*;
class CountWindowsSumK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextLong();
        if (k < 1 || k > n) { System.out.println(0); return; }
        long sum = 0;
        for (int i = 0; i < k; i++) sum += a[i];
        int count = sum == k ? 1 : 0;
        for (int i = k; i < n; i++) {
            sum += a[i] - a[i-k];
            if (sum == k) count++;
        }
        System.out.println(count);
    }
}