public class Product {
    public static void main(String[] args) {
        int n = 12;
        int product = 1;
        n = Math.abs(n);
        while (n > 0) {
            int digit = n % 10;
            product = product * digit;
            n = n / 10;
        }
        System.out.println("Product = " + product);
    }
}