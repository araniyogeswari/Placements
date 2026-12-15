public class MinimumSumSubarrayOfSizeK {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, 4, -1, 2};
        int k = 3;

        if (k <= 0 || k > arr.length) {
            System.out.println("Invalid K");
            return;
        }

        int minSum = Integer.MAX_VALUE;

        for (int i = 0; i <= arr.length - k; i++) {
            int sum = 0;
            for (int j = i; j < i + k; j++) {
                sum += arr[j];
            }
            if (sum < minSum) {
                minSum = sum;
            }
        }

        System.out.println("Minimum Sum of Size K: " + minSum);
    }
}
