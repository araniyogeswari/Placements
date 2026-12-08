
public class Basic3 {
    public static void main(String[] args) {
        int n = 12345;
        String s = String.valueOf(n);
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            sum += s.charAt(i) - '0';
        }

        System.out.println("Sum of digits: " + sum);
    }
}
/*
public class Basic1 {
    public static void main(String[] args) {
        int n = 12345;
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }

        System.out.println("Sum of digits: " + sum);
    }
}
 */