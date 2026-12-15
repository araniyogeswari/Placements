public class MaximumSubarrayWithIndices {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, 4, -1, 2};
        int maxSum = Integer.MIN_VALUE;
        int start = 0;
        int end = -1;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if (sum > maxSum) {
                    maxSum = sum;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Sum: " + maxSum);
        System.out.println("Starting Index: " + start);
        System.out.println("Ending Index: " + end);
        System.out.print("Subarray: ");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
