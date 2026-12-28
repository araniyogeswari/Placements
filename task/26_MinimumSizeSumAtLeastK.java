import java.util.*;
class MinimumSizeSumAtLeastK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); long k = sc.nextLong();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextLong();
        int l = 0, ans = n+1; long sum = 0;
        for (int r = 0; r < n; r++) {
            sum += a[r];
            while (sum >= k) {
                ans = Math.min(ans, r-l+1);
                sum -= a[l++];
            }
        }
        System.out.println(ans == n+1 ? 0 : ans);
    }
}