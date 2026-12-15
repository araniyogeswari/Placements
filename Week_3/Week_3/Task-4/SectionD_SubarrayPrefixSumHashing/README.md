# Section D: Subarray + Prefix Sum + Hashing

All five solutions use the **Prefix Sum + Hashing** pattern in `O(n)` time.

## Files

1. [`CountSubarraysSumEqualsK.java`](CountSubarraysSumEqualsK.java) — Count subarrays whose sum equals `K` (`O(n)` time, `O(n)` space).
2. [`HasZeroSumSubarray.java`](HasZeroSumSubarray.java) — Check whether an array contains a zero-sum subarray (`O(n)` time, `O(n)` space).
3. [`LongestSubarraySumEqualsK.java`](LongestSubarraySumEqualsK.java) — Find the longest subarray whose sum equals `K` (`O(n)` time, `O(n)` space).
4. [`CountSubarraysDivisibleByK.java`](CountSubarraysDivisibleByK.java) — Count subarrays whose sum is divisible by `K` (`O(n)` time, `O(min(n, |K|))` space).
5. [`LongestEqualZeroAndOneSubarray.java`](LongestEqualZeroAndOneSubarray.java) — Find the longest subarray with equal `0`s and `1`s (`O(n)` time, `O(n)` space).

## Compile and Run

```powershell
javac SectionD_SubarrayPrefixSumHashing/*.java
java -cp SectionD_SubarrayPrefixSumHashing CountSubarraysSumEqualsK
java -cp SectionD_SubarrayPrefixSumHashing HasZeroSumSubarray
java -cp SectionD_SubarrayPrefixSumHashing LongestSubarraySumEqualsK
java -cp SectionD_SubarrayPrefixSumHashing CountSubarraysDivisibleByK
java -cp SectionD_SubarrayPrefixSumHashing LongestEqualZeroAndOneSubarray
```
