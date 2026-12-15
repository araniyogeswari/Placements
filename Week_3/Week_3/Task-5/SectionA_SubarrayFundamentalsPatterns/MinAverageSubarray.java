import java.util.Arrays;

/**
 * 2. Find the subarray with the minimum average value.
 *
 * <p>Includes both interpretations:
 * <ul>
 *   <li>Unconstrained length ({@link #findMinAverageSubarray(int[])}): Since the average of any
 *       subarray cannot be less than its minimum element, the single-element subarray containing
 *       the minimum value achieves the minimum possible average in O(n) time and O(1) space.</li>
 *   <li>Fixed window size {@code k} ({@link #findMinAverageSubarrayOfSizeK(int[], int)}): Uses a
 *       fixed-size sliding window in O(n) time and O(1) space.</li>
 * </ul>
 */
public class MinAverageSubarray {

    /**
     * Returns a non-empty subarray (of any length >= 1) with the minimum average value.
     */
    public static int[] findMinAverageSubarray(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }

        int minVal = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < minVal) {
                minVal = nums[i];
            }
        }
        return new int[]{minVal};
    }

    /**
     * Returns the contiguous subarray of fixed length {@code k} with the minimum average value.
     */
    public static int[] findMinAverageSubarrayOfSizeK(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid window size k=" + k);
        }

        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        long minSum = windowSum;
        int bestStart = 0;

        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            if (windowSum < minSum) {
                minSum = windowSum;
                bestStart = i - k + 1;
            }
        }
        return Arrays.copyOfRange(nums, bestStart, bestStart + k);
    }

    public static void main(String[] args) {
        int[] a1 = {3, 7, 90, 20, 10, 50, 40};
        int[] resAny = findMinAverageSubarray(a1);
        int[] resK3 = findMinAverageSubarrayOfSizeK(a1, 3);
        if (!Arrays.equals(resAny, new int[]{3})) {
            throw new AssertionError("Unexpected min-avg (any length): " + Arrays.toString(resAny));
        }
        if (!Arrays.equals(resK3, new int[]{20, 10, 50})) {
            throw new AssertionError("Unexpected min-avg (k=3): " + Arrays.toString(resK3));
        }
        System.out.println("Any length: " + Arrays.toString(resAny));
        System.out.println("Fixed k=3 : " + Arrays.toString(resK3));
        System.out.println("All MinAverageSubarray tests passed.");
    }
}
