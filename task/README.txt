SLIDING WINDOW PRACTICE - TASKS 17 TO 32

Each task is in a separate Java file. Compile and run one file at a time:
    javac 17_MaximumSumK.java
    java MaximumSumK

Input formats:
17-23: n k, followed by n array elements.
    Task 20 counts windows of size k whose sum is equal to k.
24: string, then k.
25: n k, then n non-negative array elements.
26: n target, then n positive array elements.
27: one string.
28-29: one string, then k.
30: n k, then n binary values (0 or 1).
31: n k, then n positive integers.
32: source string, then target string (use strings without spaces).

Notes:
- Tasks 21 and 22 use a deque for O(n) time.
- Task 23 uses a frequency map.
- Task 29 prints the COUNT of substrings containing exactly k distinct characters.
- Task 32 prints the minimum window substring, or an empty line if none exists.
- Task 20 interprets the requested K as both the window size and required sum.
