import java.util.*;

public class PivotIndex {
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

        for (int i = 0; i < n; i++) {
            int right = total - left - arr[i];

            if (left == right) {
                System.out.println("Pivot Index: " + i);
                sc.close();
                return;
            }
            left += arr[i];
        }

        System.out.println("Pivot Index Not Found");
        sc.close();
    }
}
