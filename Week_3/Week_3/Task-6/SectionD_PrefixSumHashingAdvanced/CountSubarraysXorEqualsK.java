import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 5. Find the number of subarrays whose XOR is equal to K.
 *
 * <p>Because {@code xor(l..r) = prefixXor[r] ^ prefixXor[l - 1]}, a subarray ending at {@code r}
 * has XOR equal to {@code k} iff {@code prefixXor[l - 1] == prefixXor[r] ^ k}.
 *
 * <p>Time Complexity: O(n)
 * <p>Space Complexity: O(n)
 */
public class CountSubarraysXorEqualsK {

    /**
     * Returns the count of contiguous subarrays whose bitwise XOR equals {@code k}.
     */
    public static long countXorEqualsK(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Map<Integer, Long> freq = new HashMap<>();
        freq.put(0, 1L);

        int prefixXor = 0;
        long count = 0;

        for (int num : nums) {
            prefixXor ^= num;
            // Query before inserting prefixXor so k == 0 does not match the empty subarray.
            count += freq.getOrDefault(prefixXor ^ k, 0L);
            freq.put(prefixXor, freq.getOrDefault(prefixXor, 0L) + 1L);
        }
        return count;
    }

    private static void verify(int[] nums, int k, long expected) {
        long actual = countXorEqualsK(nums, k);
        if (actual != expected) {
            throw new AssertionError(
                    String.format("Failed for nums=%s, k=%d: expected %d, got %d",
                            Arrays.toString(nums), k, expected, actual));
        }
        System.out.printf("nums=%s, k=%d -> count=%d%n", Arrays.toString(nums), k, actual);
    }

    public static void main(String[] args) {
        verify(new int[]{4, 2, 2, 6, 4}, 6, 4);
        verify(new int[]{5, 6, 7, 8, 9}, 5, 2);
        verify(new int[]{0, 0, 0}, 0, 6);
        verify(new int[]{}, 0, 0);
        System.out.println("All CountSubarraysXorEqualsK tests passed.");
    }
}
