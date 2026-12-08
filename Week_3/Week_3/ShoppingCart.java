import java.util.Scanner;
 class ShoppingCart {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double subtotal = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.print("Enter price of product " + i + ": ");
            double price = sc.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            subtotal = subtotal + (price * quantity);
        }

        double gst = subtotal * 18 / 100;

        double discount = 0;

        if (subtotal > 3000) {
            discount = subtotal * 5 / 100;
        }

        double finalBill = subtotal + gst - discount;

        System.out.println("Subtotal: " + subtotal);
        System.out.println("GST: " + gst);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + finalBill);

        sc.close();
    }
}
