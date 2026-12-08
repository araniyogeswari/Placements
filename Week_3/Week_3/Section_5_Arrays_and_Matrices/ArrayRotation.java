import java.util.Scanner;

public class ArrayRotation {
    static void reverse(int[] a, int left, int right) {
        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
    }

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
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        System.out.print("Enter left rotation count K: ");
        int k = sc.nextInt();
        k = ((k % n) + n) % n;

        // In-place left rotation using three reversals.
        reverse(a, 0, k - 1);
        reverse(a, k, n - 1);
        reverse(a, 0, n - 1);

        System.out.println("Rotated array:");
        for (int value : a) System.out.print(value + " ");
        System.out.println();
        sc.close();
    }
}
