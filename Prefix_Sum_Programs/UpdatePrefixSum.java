import java.util.*;

public class UpdatePrefixSum {
    static int[] buildPrefix(int[] arr) {
        int[] prefix = new int[arr.length];
        if (arr.length > 0) {
            prefix[0] = arr[0];
            for (int i = 1; i < arr.length; i++)
                prefix[i] = prefix[i - 1] + arr[i];
        }
        return prefix;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int index = sc.nextInt();
        int value = sc.nextInt();

        if (index < 0 || index >= n) {
            System.out.println("Invalid index");
        } else {
            arr[index] = value;
            int[] prefix = buildPrefix(arr);

            System.out.println("Updated Array: " + Arrays.toString(arr));
            System.out.println("Prefix Sum: " + Arrays.toString(prefix));

            int l = sc.nextInt();
            int r = sc.nextInt();

            if (l < 0 || r >= n || l > r) {
                System.out.println("Invalid range");
            } else {
                int sum = prefix[r] - (l > 0 ? prefix[l - 1] : 0);
                System.out.println("Range Sum: " + sum);
            }
        }
        sc.close();
    }
}
