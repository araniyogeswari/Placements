import java.util.Scanner;

public class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }

        int[] a = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        // Boyer-Moore majority vote candidate selection.
        int candidate = 0, count = 0;
        for (int value : a) {
            if (count == 0) candidate = value;
            count += (value == candidate) ? 1 : -1;
        }

        // Verify that the candidate occurs more than n / 2 times.
        int occurrences = 0;
        for (int value : a) {
            if (value == candidate) occurrences++;
        }

        if (occurrences > n / 2) {
            System.out.println("Majority element: " + candidate);
        } else {
            System.out.println("No majority element exists.");
        }
        sc.close();
    }
}
