public class MaximumCircularSubarraySum {
    public static void main(String[] args) {
        int[] arr = {5, -3, 5};
        int total = arr[0], currentMax = arr[0], maxSum = arr[0];
        int currentMin = arr[0], minSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            total += arr[i];
            currentMax = Math.max(arr[i], currentMax + arr[i]);
            maxSum = Math.max(maxSum, currentMax);
            currentMin = Math.min(arr[i], currentMin + arr[i]);
            minSum = Math.min(minSum, currentMin);
        }

        if (maxSum < 0) {
            System.out.println("Maximum Circular Subarray Sum: " + maxSum);
        } else {
            System.out.println("Maximum Circular Subarray Sum: "
                    + Math.max(maxSum, total - minSum));
        }
    }
}
