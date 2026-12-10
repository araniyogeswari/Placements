import java.util.*;

public class PrefixSum {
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

        System.out.println(Arrays.toString(prefix));
        sc.close();
    }
}
