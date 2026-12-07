
import java.util.Scanner;

public class EmployeePerformance{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double total = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.print("Enter performance score " + i + ": ");
            double score = sc.nextDouble();

            if (score < 0 || score > 100) {
                System.out.println("Invalid score");
                sc.close();
                return;
            }

            total = total + score;
        }

        double average = total / 5;

        System.out.println("Total Score: " + total);
        System.out.println("Average Score: " + average);

        if (average >= 90) {

            System.out.println("Rating: Excellent");

        } else if (average >= 75) {

            System.out.println("Rating: Good");

        } else if (average >= 50) {

            System.out.println("Rating: Average");

        } else {

            System.out.println("Rating: Needs Improvement");
        }

        sc.close();
    }
}
