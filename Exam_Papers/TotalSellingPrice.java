 import java.util.Scanner;
public class TotalSellingPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double cp = sc.nextDouble();
        double profit = sc.nextDouble();

        double sp = cp + (cp * profit / 100);

        System.out.println("Selling Price = " + sp);
    }
}