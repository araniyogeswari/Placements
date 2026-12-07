
import java.util.Scanner;

public class VehicleInsurance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle type (Bike/Car/Truck): ");
        String type = sc.next();

        System.out.print("Enter vehicle age: ");
        int age = sc.nextInt();

        System.out.print("Enter engine capacity in CC: ");
        int cc = sc.nextInt();

        double premium = 0;

        if (age < 0 || cc <= 0) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        switch (type.toLowerCase()) {

            case "bike":
                premium = 2000;
                break;

            case "car":
                premium = 5000;
                break;

            case "truck":
                premium = 10000;
                break;

            default:
                System.out.println("Invalid vehicle type");
                sc.close();
                return;
        }

        if (age > 10) {
            premium = premium + (premium * 20 / 100);
        }

        if (cc > 1500) {
            premium = premium + (premium * 30 / 100);
        }

        System.out.println("Vehicle Type: " + type);
        System.out.println("Insurance Premium: ₹" + premium);

        sc.close();
    }
}
