public class MaximumSubarraySumAllNegative {
    public static void main(String[] args) {
        int[] arr = {-8, -3, -6, -2, -5, -4};
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxSum) {
                maxSum = arr[i];
            }
        }
        System.out.println("Maximum Subarray Sum: " + maxSum);
    }
}
