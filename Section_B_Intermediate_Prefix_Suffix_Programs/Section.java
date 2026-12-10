
import java.util.*;

public class SectionC {

    static Scanner sc = new Scanner(System.in);

    static int[] readArray() {
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        return arr;
    }

    static void missingNumber() {
        int[] arr = readArray();
        int n = arr.length + 1;

        int total = n * (n + 1) / 2;
        int sum = 0;

        for (int x : arr) {
            sum += x;
        }

        System.out.println("Missing number: " + (total - sum));
    }

    static void duplicateElement() {
        int[] arr = readArray();
        Set<Integer> set = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();

        for (int x : arr) {
            if (!set.add(x)) {
                duplicates.add(x);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No duplicate elements");
        } else {
            System.out.println("Duplicate elements: " + duplicates);
        }
    }

    static void leaders() {
        int[] arr = readArray();

        if (arr.length == 0) {
            System.out.println("Array is empty");
            return;
        }

        int max = arr[arr.length - 1];
        List<Integer> result = new ArrayList<>();

        result.add(max);

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] > max) {
                max = arr[i];
                result.add(max);
            }
        }

        Collections.reverse(result);
        System.out.println("Leaders: " + result);
    }

    static void majorityElement() {
        int[] arr = readArray();

        if (arr.length == 0) {
            System.out.println("Array is empty");
            return;
        }

        int candidate = 0;
        int count = 0;

        for (int x : arr) {
            if (count == 0) {
                candidate = x;
            }

            count += (x == candidate) ? 1 : -1;
        }

        count = 0;

        for (int x : arr) {
            if (x == candidate) {
                count++;
            }
        }

        if (count > arr.length / 2) {
            System.out.println("Majority element: " + candidate);
        } else {
            System.out.println("No majority element");
        }
    }

    static void maximumDifference() {
        int[] arr = readArray();

        if (arr.length < 2) {
            System.out.println("At least two elements are required");
            return;
        }

        int min = arr[0];
        int maxDiff = arr[1] - arr[0];

        for (int i = 1; i < arr.length; i++) {
            maxDiff = Math.max(maxDiff, arr[i] - min);
            min = Math.min(min, arr[i]);
        }

        System.out.println("Maximum difference: " + maxDiff);
    }

    static void maximumSubarraySum() {
        int[] arr = readArray();

        if (arr.length == 0) {
            System.out.println("Array is empty");
            return;
        }

        int current = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            current = Math.max(arr[i], current + arr[i]);
            max = Math.max(max, current);
        }

        System.out.println("Maximum subarray sum: " + max);
    }

    static void twoSum() {
        int[] arr = readArray();

        System.out.print("Enter target K: ");
        int k = sc.nextInt();

        Map<Integer, Integer> map = new HashMap<>();
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            int required = k - arr[i];

            if (map.containsKey(required)) {
                System.out.println("Pair: " + required + " + " + arr[i]);
                System.out.println("Indices: " + map.get(required) + ", " + i);
                found = true;
                break;
            }

            map.putIfAbsent(arr[i], i);
        }

        if (!found) {
            System.out.println("No pair found");
        }
    }

    static void sortZerosOnesTwos() {
        int[] arr = readArray();

        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else if (arr[mid] == 2) {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            } else {
                System.out.println("Array must contain only 0, 1 and 2");
                return;
            }
        }

        System.out.println("Sorted array: " + Arrays.toString(arr));
    }

    static void mergeSortedArrays() {
        System.out.println("First sorted array:");
        int[] a = readArray();

        System.out.println("Second sorted array:");
        int[] b = readArray();

        int[] merged = new int[a.length + b.length];

        int i = 0, j = 0, k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                merged[k++] = a[i++];
            } else {
                merged[k++] = b[j++];
            }
        }

        while (i < a.length) {
            merged[k++] = a[i++];
        }

        while (j < b.length) {
            merged[k++] = b[j++];
        }

        System.out.println("Merged array: " + Arrays.toString(merged));
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- SECTION C: ARRAY OPTIMIZATION ---");
            System.out.println("17. Find Missing Number");
            System.out.println("18. Find Duplicate Element");
            System.out.println("19. Leaders in an Array");
            System.out.println("20. Majority Element");
            System.out.println("21. Maximum Difference");
            System.out.println("22. Maximum Subarray Sum");
            System.out.println("23. Two Sum Problem");
            System.out.println("24. Sort 0s, 1s and 2s");
            System.out.println("25. Merge Two Sorted Arrays");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 17:
                    missingNumber();
                    break;

                case 18:
                    duplicateElement();
                    break;

                case 19:
                    leaders();
                    break;

                case 20:
                    majorityElement();
                    break;

                case 21:
                    maximumDifference();
                    break;

                case 22:
                    maximumSubarraySum();
                    break;

                case 23:
                    twoSum();
                    break;

                case 24:
                    sortZerosOnesTwos();
                    break;

                case 25:
                    mergeSortedArrays();
                    break;

                case 0:
                    System.out.println("Program ended.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
