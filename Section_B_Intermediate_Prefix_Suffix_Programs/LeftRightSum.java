import java.util.*;

public class LeftRightSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int sum = 0;
        for (int i = n - 1; i >= 0; i--) {
            right[i] = sum;
            sum += arr[i];
        }

        int left = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("Index " + i + " Left Sum: " + left
                    + " Right Sum: " + right[i]);
            left += arr[i];
        }
        sc.close();
    }
}
