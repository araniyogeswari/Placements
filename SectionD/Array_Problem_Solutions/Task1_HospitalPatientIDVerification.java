import java.util.Scanner;

public class Task1_HospitalPatientIDVerification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of patient IDs: ");
        int n = sc.nextInt();

        int[] ids = new int[n];
        System.out.println("Enter patient IDs in sorted order:");
        for (int i = 0; i < n; i++) {
            ids[i] = sc.nextInt();
        }

        System.out.print("Enter patient ID to search: ");
        int key = sc.nextInt();

        int low = 0;
        int high = n - 1;
        int index = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (ids[mid] == key) {
                index = mid;
                break;
            } else if (ids[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (index != -1) {
            System.out.println("Patient ID exists");
            System.out.println("Index: " + index);
        } else {
            System.out.println("Patient ID does not exist");
        }

        sc.close();
    }
}
