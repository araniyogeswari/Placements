import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 1. Find the number of subarrays having an equal number of even and odd elements.
 *
 * <p>Maps even elements to {@code +1} and odd elements to {@code -1}, reducing the problem to
 * counting zero-sum subarrays via a prefix-balance frequency map.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(n)
 */
public class CountEqualEvenAndOddSubarrays {

    /**
     * Returns the count of contiguous subarrays with an equal number of even and odd integers.
     */
    public static long countEqualEvenOdd(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Map<Integer, Long> freq = new HashMap<>();
        freq.put(0, 1L);

        int balance = 0;
        long count = 0;

        for (int num : nums) {
            balance += (num % 2 == 0) ? 1 : -1;
            long matches = freq.getOrDefault(balance, 0L);
            count += matches;
            freq.put(balance, matches + 1L);
        }
        return count;
    }

    private static void verify(int[] nums, long expected) {
        long actual = countEqualEvenOdd(nums);
        if (actual != expected) {
            throw new AssertionError(
                    String.format("Failed for nums=%s: expected %d, got %d",
                            Arrays.toString(nums), expected, actual));
        }
        System.out.printf("nums=%s -> count=%d%n", Arrays.toString(nums), actual);
    }

    public static void main(String[] args) {
        verify(new int[]{1, 2, 1, 2}, 4);
        verify(new int[]{2, 5, 7, 8}, 3);
        verify(new int[]{-2, -3, 0, 5}, 4);
        verify(new int[]{2, 4, 6}, 0);
        verify(new int[]{}, 0);
        System.out.println("All CountEqualEvenAndOddSubarrays tests passed.");
    }
}
