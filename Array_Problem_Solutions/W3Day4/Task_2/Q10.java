
import java.util.*;

public class Q10 {
    public static void main(String[] args) {
        int[] arr = {10, 22, 28, 29, 30, 40};
        int k = 54;

        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;

        int minDiff = Integer.MAX_VALUE;
        int a = 0, b = 0;

        while (left < right) {
            int sum = arr[left] + arr[right];
            int diff = Math.abs(k - sum);

            if (diff < minDiff) {
                minDiff = diff;
                a = arr[left];
                b = arr[right];
            }

            if (sum < k)
                left++;
            else if (sum > k)
                right--;
            else
                break;
        }

        System.out.println(a + " + " + b + " = " + (a + b));
    }
}
