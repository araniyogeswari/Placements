
import java.util.*;

public class SectionC {

    static Scanner sc = new Scanner(System.in);

    static void subarraySumEqualsK() {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] a = new int[n];
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0, count = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
            count += map.getOrDefault(sum - k, 0);
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        System.out.println("Count: " + count);
    }

    static void zeroSumSubarray() {
        int n = sc.nextInt();
        Set<Integer> set = new HashSet<>();
        set.add(0);
        int sum = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            sum += sc.nextInt();
            if (set.contains(sum))
                found = true;
            set.add(sum);
        }
        System.out.println(found ? "Zero sum subarray exists" : "No zero sum subarray");
    }

    static void longestSubarraySumK() {
        int n = sc.nextInt();
        int k = sc.nextInt();
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0, max = 0;

        for (int i = 0; i < n; i++) {
            sum += sc.nextInt();
            if (map.containsKey(sum - k))
                max = Math.max(max, i - map.get(sum - k));
            map.putIfAbsent(sum, i);
        }
        System.out.println("Longest length: " + max);
    }

    static void countZeroSumSubarrays() {
        int n = sc.nextInt();
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0, count = 0;

        for (int i = 0; i < n; i++) {
            sum += sc.nextInt();
            count += map.getOrDefault(sum, 0);
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        System.out.println("Count: " + count);
    }

    static void equalZerosAndOnes() {
        int n = sc.nextInt();
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0, max = 0;

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            sum += (x == 0) ? -1 : 1;

            if (map.containsKey(sum))
                max = Math.max(max, i - map.get(sum));
            else
                map.put(sum, i);
        }
        System.out.println("Longest length: " + max);
    }

    static void countSubarraysWithEqualSum() {
        subarraySumEqualsK();
    }

    static void subarraySumDivisibleByK() {
        int n = sc.nextInt();
        int k = sc.nextInt();

        if (k == 0) {
            System.out.println("K cannot be zero");
            return;
        }

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0, count = 0;

        for (int i = 0; i < n; i++) {
            sum += sc.nextInt();
            int rem = ((sum % k) + k) % k;
            count += map.getOrDefault(rem, 0);
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }
        System.out.println("Count: " + count);
    }

    static void longestEqualZerosAndOnes() {
        equalZerosAndOnes();
    }

    static void countSubarraysWithGivenXOR() {
        int n = sc.nextInt();
        int k = sc.nextInt();
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int xor = 0, count = 0;

        for (int i = 0; i < n; i++) {
            xor ^= sc.nextInt();
            count += map.getOrDefault(xor ^ k, 0);
            map.put(xor, map.getOrDefault(xor, 0) + 1);
        }
        System.out.println("Count: " + count);
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- SECTION C: PREFIX SUM + HASHING ---");
            System.out.println("17. Subarray Sum Equals K");
            System.out.println("18. Zero Sum Subarray");
            System.out.println("19. Longest Subarray With Sum K");
            System.out.println("20. Count Zero Sum Subarrays");
            System.out.println("21. Equal Number of Zeros and Ones");
            System.out.println("22. Count Subarrays With Given Sum");
            System.out.println("23. Subarray Sum Divisible by K");
            System.out.println("24. Longest Subarray With Equal Zeros and Ones");
            System.out.println("25. Count Subarrays With Given XOR");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 17: subarraySumEqualsK(); break;
                case 18: zeroSumSubarray(); break;
                case 19: longestSubarraySumK(); break;
                case 20: countZeroSumSubarrays(); break;
                case 21: equalZerosAndOnes(); break;
                case 22: countSubarraysWithEqualSum(); break;
                case 23: subarraySumDivisibleByK(); break;
                case 24: longestEqualZerosAndOnes(); break;
                case 25: countSubarraysWithGivenXOR(); break;
                case 0:
                    System.out.println("Program ended.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
