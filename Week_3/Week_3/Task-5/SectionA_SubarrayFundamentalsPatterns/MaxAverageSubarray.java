import java.util.Arrays;

/**
 * 1. Find the subarray with the maximum average value.
 *
 * <p>Includes both interpretations:
 * <ul>
 *   <li>Unconstrained length ({@link #findMaxAverageSubarray(int[])}): Since the average of any
 *       subarray cannot exceed its maximum element, the single-element subarray containing the
 *       maximum value achieves the maximum possible average in O(n) time and O(1) space.</li>
 *   <li>Fixed window size {@code k} ({@link #findMaxAverageSubarrayOfSizeK(int[], int)}): Uses a
 *       fixed-size sliding window in O(n) time and O(1) space.</li>
 * </ul>
 */
public class MaxAverageSubarray {

    /**
     * Returns a non-empty subarray (of any length >= 1) with the maximum average value.
     */
    public static int[] findMaxAverageSubarray(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }

        int maxVal = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > maxVal) {
                maxVal = nums[i];
            }
        }
        return new int[]{maxVal};
    }

    /**
     * Returns the contiguous subarray of fixed length {@code k} with the maximum average value.
     */
    public static int[] findMaxAverageSubarrayOfSizeK(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid window size k=" + k);
        }

        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        long maxSum = windowSum;
        int bestStart = 0;

        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            if (windowSum > maxSum) {
                maxSum = windowSum;
                bestStart = i - k + 1;
            }
        }
        return Arrays.copyOfRange(nums, bestStart, bestStart + k);
    }

    public static void main(String[] args) {
        int[] a1 = {1, 12, -5, -6, 50, 3};
        int[] resAny = findMaxAverageSubarray(a1);
        int[] resK4 = findMaxAverageSubarrayOfSizeK(a1, 4);
        if (!Arrays.equals(resAny, new int[]{50})) {
            throw new AssertionError("Unexpected max-avg (any length): " + Arrays.toString(resAny));
        }
        if (!Arrays.equals(resK4, new int[]{12, -5, -6, 50})) {
            throw new AssertionError("Unexpected max-avg (k=4): " + Arrays.toString(resK4));
        }
        System.out.println("Any length: " + Arrays.toString(resAny));
        System.out.println("Fixed k=4 : " + Arrays.toString(resK4));
        System.out.println("All MaxAverageSubarray tests passed.");
    }
}
