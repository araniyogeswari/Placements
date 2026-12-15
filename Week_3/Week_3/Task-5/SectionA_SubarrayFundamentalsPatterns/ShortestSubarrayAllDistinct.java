import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * 6. Find the shortest subarray containing at least one occurrence of every distinct element
 * in the array.
 *
 * <p>First counts the total number of distinct elements in {@code nums}, then uses a variable-size
 * sliding window to find the shortest window containing all of them.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(d) where {@code d} is the number of distinct elements
 */
public class ShortestSubarrayAllDistinct {

    /**
     * Returns the shortest contiguous subarray containing every distinct value present in {@code nums}.
     */
    public static int[] findShortestAllDistinct(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }

        Set<Integer> distinct = new HashSet<>();
        for (int num : nums) {
            distinct.add(num);
        }
        int required = distinct.size();

        Map<Integer, Integer> windowFreq = new HashMap<>();
        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int bestStart = 0;

        for (int right = 0; right < nums.length; right++) {
            windowFreq.put(nums[right], windowFreq.getOrDefault(nums[right], 0) + 1);

            while (windowFreq.size() == required) {
                int len = right - left + 1;
                if (len < minLen) {
                    minLen = len;
                    bestStart = left;
                }

                int leftVal = nums[left];
                int updated = windowFreq.get(leftVal) - 1;
                if (updated == 0) {
                    windowFreq.remove(leftVal);
                } else {
                    windowFreq.put(leftVal, updated);
                }
                left++;
            }
        }
        return Arrays.copyOfRange(nums, bestStart, bestStart + minLen);
    }

    private static void verify(int[] nums, int[] expected) {
        int[] actual = findShortestAllDistinct(nums);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(
                    String.format("Failed for nums=%s: expected %s, got %s",
                            Arrays.toString(nums), Arrays.toString(expected), Arrays.toString(actual)));
        }
        System.out.printf("nums=%s -> shortest=%s%n",
                Arrays.toString(nums), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        verify(new int[]{1, 2, 2, 3, 1}, new int[]{2, 3, 1});
        verify(new int[]{7, 3, 7, 3, 1, 3, 4, 1}, new int[]{7, 3, 1, 3, 4});
        verify(new int[]{4, 4, 4}, new int[]{4});
        verify(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        verify(new int[]{}, new int[]{});
        System.out.println("All ShortestSubarrayAllDistinct tests passed.");
    }
}
