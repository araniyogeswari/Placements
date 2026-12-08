import java.util.Scanner;

public class StudentRankList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of students must be positive.");
            sc.close();
            return;
        }

        String[] names = new String[n];
        double[] marks = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student " + (i + 1) + " name: ");
            names[i] = sc.next();
            System.out.print("Enter marks (0-100): ");
            marks[i] = sc.nextDouble();
            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks.");
                sc.close();
                return;
            }
        }

        // Selection sort in descending order, keeping names with marks.
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (marks[j] > marks[maxIndex]) maxIndex = j;
            }
            double tempMark = marks[i];
            marks[i] = marks[maxIndex];
            marks[maxIndex] = tempMark;

            String tempName = names[i];
            names[i] = names[maxIndex];
            names[maxIndex] = tempName;
        }

        System.out.println("\nRank List:");
        for (int i = 0; i < n; i++) {
            System.out.printf("%d. %s - %.2f%n", i + 1, names[i], marks[i]);
        }

        System.out.println("\nTop Three Students:");
        for (int i = 0; i < Math.min(3, n); i++) {
            System.out.printf("%d. %s - %.2f%n", i + 1, names[i], marks[i]);
        }
        sc.close();
    }
}
