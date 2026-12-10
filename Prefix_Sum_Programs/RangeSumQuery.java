import java.util.*;

public class RangeSumQuery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] prefix = new int[n];

        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        if (n > 0) {
            prefix[0] = arr[0];
            for (int i = 1; i < n; i++)
                prefix[i] = prefix[i - 1] + arr[i];
        }

        int q = sc.nextInt();
        while (q-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();

            if (l < 0 || r >= n || l > r) {
                System.out.println("Invalid range");
            } else {
                int sum = prefix[r] - (l > 0 ? prefix[l - 1] : 0);
                System.out.println(sum);
            }
        }
        sc.close();
    }
}
