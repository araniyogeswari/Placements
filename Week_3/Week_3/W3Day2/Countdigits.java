//Write a Java program to count the number of digits in a given number.
public class Countdigits {
    public static void main(String[] args) {
        int n = 12345;
        int count = 0;
        n = Math.abs(n);
        if (n == 0) {
            count = 1;
        } else {
            while (n > 0) {
                count++;
                n = n / 10;
            }
        }
        System.out.println("Digit Count = " + count);
    }
}