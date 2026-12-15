public class MaximumSumOfTwoNonOverlappingSubarrays {
    public static void main(String[] args) {
        int[] arr = {1, 2, -1, 2, -3, 2, 2};

        if (arr.length < 2) {
            System.out.println("At least two elements are required");
            return;
        }

        int n = arr.length;
        int[] leftBest = new int[n];
        int[] rightBest = new int[n];

        int current = arr[0];
        leftBest[0] = arr[0];
        for (int i = 1; i < n; i++) {
            current = Math.max(arr[i], current + arr[i]);
            leftBest[i] = Math.max(leftBest[i - 1], current);
        }

        current = arr[n - 1];
        rightBest[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            current = Math.max(arr[i], current + arr[i]);
            rightBest[i] = Math.max(rightBest[i + 1], current);
        }

        int answer = Integer.MIN_VALUE;
        for (int i = 0; i < n - 1; i++) {
            answer = Math.max(answer, leftBest[i] + rightBest[i + 1]);
        }
        System.out.println("Maximum Sum of Two Non-Overlapping Subarrays: " + answer);
    }
}
