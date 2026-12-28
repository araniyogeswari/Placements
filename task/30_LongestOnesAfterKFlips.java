import java.util.*;
class LongestOnesAfterKFlips {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int l = 0, zeros = 0, ans = 0;
        for (int r = 0; r < n; r++) {
            if (a[r] == 0) zeros++;
            while (zeros > k) if (a[l++] == 0) zeros--;
            ans = Math.max(ans,r-l+1);
        }
        System.out.println(ans);
    }
}