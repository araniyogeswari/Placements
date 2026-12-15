public class MinimumSubarraySumKadane {
    public static void main(String[] args) {
        int[] arr = {2, -5, 3, -1, 4, -6, 2};
        int currentSum = arr[0], minSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.min(arr[i], currentSum + arr[i]);
            minSum = Math.min(minSum, currentSum);
        }
        System.out.println("Minimum Subarray Sum: " + minSum);
    }
}
