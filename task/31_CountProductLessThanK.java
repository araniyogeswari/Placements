import java.util.*;
class CountProductLessThanK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); long k = sc.nextLong();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        if (k <= 1) { System.out.println(0); return; }
        long product = 1, ans = 0; int l = 0;
        for (int r = 0; r < n; r++) {
            product *= a[r];
            while (product >= k && l <= r) product /= a[l++];
            ans += r-l+1;
        }
        System.out.println(ans);
    }
}