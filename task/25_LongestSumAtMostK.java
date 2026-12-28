import java.util.*;
class LongestSumAtMostK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); long k = sc.nextLong();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextLong();
        int l = 0, ans = 0; long sum = 0;
        for (int r = 0; r < n; r++) {
            sum += a[r];
            while (l <= r && sum > k) sum -= a[l++];
            ans = Math.max(ans, r-l+1);
        }
        System.out.println(ans);
    }
}