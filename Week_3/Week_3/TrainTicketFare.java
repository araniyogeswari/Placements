import java.util.Scanner;
public class TrainTicketFare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();
        System.out.print("Enter distance in km: ");
        double distance = sc.nextDouble();
        System.out.print("Enter class (General/Sleeper/AC): ");
        String travelClass = sc.next();
        double rate = 0;
        if (age < 0 || distance <= 0) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }
        switch (travelClass.toLowerCase()) {
            case "general":
                rate = 1;
                break;
            case "sleeper":
                rate = 2;
                break;
            case "ac":
                rate = 4;
                break;
            default:
                System.out.println("Invalid class");
                sc.close();
                return;
        }
        double basicFare = distance * rate;
        double discount = 0;
        if (age < 5) {
            discount = 100;
        } else if (age <= 12) {
            discount = 50;
        } else if (age >= 60) {
            discount = 20;
        }
        double finalFare;
        if (discount == 100) {
            finalFare = 0;
        } else {
            finalFare = basicFare -
                    (basicFare * discount / 100);
        }
        System.out.println("Basic Fare: " + basicFare);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Final Ticket Fare: " + finalFare);
        sc.close();
    }
}
