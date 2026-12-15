import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 7. Find the subarray with the maximum number of distinct elements.
 *
 * <p>Includes two standard interpretations:
 * <ul>
 *   <li>Unconstrained length ({@link #findMaxDistinctSubarray(int[])}): The maximum distinct
 *       element count achievable by any subarray equals the distinct count of the entire array;
 *       returns the shortest subarray that achieves this maximum (via
 *       {@link ShortestSubarrayAllDistinct}).</li>
 *   <li>Fixed window size {@code k} ({@link #findMaxDistinctSubarrayOfSizeK(int[], int)}): Uses a
 *       fixed-size sliding window + frequency map to find the length-{@code k} subarray with the
 *       most distinct elements in O(n) time.</li>
 * </ul>
 */
public class MaxDistinctElementsSubarray {

    /**
     * Returns the shortest subarray that achieves the global maximum number of distinct elements.
     */
    public static int[] findMaxDistinctSubarray(int[] nums) {
        return ShortestSubarrayAllDistinct.findShortestAllDistinct(nums);
    }

    /**
     * Returns the contiguous subarray of fixed length {@code k} with the maximum number of
     * distinct elements.
     */
    public static int[] findMaxDistinctSubarrayOfSizeK(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid window size k=" + k);
        }

        Map<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < k; i++) {
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        int maxDistinct = freq.size();
        int bestStart = 0;

        for (int i = k; i < nums.length; i++) {
            int outVal = nums[i - k];
            int remaining = freq.get(outVal) - 1;
            if (remaining == 0) {
                freq.remove(outVal);
            } else {
                freq.put(outVal, remaining);
            }

            int inVal = nums[i];
            freq.put(inVal, freq.getOrDefault(inVal, 0) + 1);

            if (freq.size() > maxDistinct) {
                maxDistinct = freq.size();
                bestStart = i - k + 1;
            }
        }
        return Arrays.copyOfRange(nums, bestStart, bestStart + k);
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 1, 3, 4, 2, 3};
        int[] resAny = findMaxDistinctSubarray(a1);
        int[] resK4 = findMaxDistinctSubarrayOfSizeK(a1, 4);
        if (!Arrays.equals(resAny, new int[]{1, 3, 4, 2})) {
            throw new AssertionError("Unexpected max-distinct (any): " + Arrays.toString(resAny));
        }
        if (!Arrays.equals(resK4, new int[]{1, 3, 4, 2})) {
            throw new AssertionError("Unexpected max-distinct (k=4): " + Arrays.toString(resK4));
        }
        System.out.println("Any length (shortest with max distinct): " + Arrays.toString(resAny));
        System.out.println("Fixed k=4 : " + Arrays.toString(resK4));
        System.out.println("All MaxDistinctElementsSubarray tests passed.");
    }
}
