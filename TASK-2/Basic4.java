public class Basic4 {
    public static void main(String[] args) {
        int n = 58329;
        String s = String.valueOf(n);
        int largest = 0;
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            if (digit > largest) {
                largest = digit;
            }
        }
        System.out.println("Largest digit: " + largest);
    }
}
/*
public class Basic1 {
    public static void main(String[] args) {
        int n = 58329;
        int largest = 0;

        while (n > 0) {
            int digit = n % 10;

            if (digit > largest) {
                largest = digit;
            }

            n /= 10;
        }

        System.out.println("Largest digit: " + largest);
    }
}
 */