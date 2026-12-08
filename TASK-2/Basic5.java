
public class Basic5 {
    public static void main(String[] args) {
        int n = 153;
        String s = String.valueOf(n);
        int power = s.length();
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            sum += (int) Math.pow(digit, power);
        }

        if (sum == n) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong Number");
        }
    }
}
/* 
public class Basic1 {
    public static void main(String[] args) {
        int n = 153;
        int temp = n;
        int digits = 0;
        int sum = 0;

        int count = n;

        do {
            digits++;
            count /= 10;
        } while (count > 0);

        temp = n;

        while (temp > 0) {
            int digit = temp % 10;
            int power = 1;

            for (int i = 1; i <= digits; i++) {
                power *= digit;
            }

            sum += power;
            temp /= 10;
        }

        if (sum == n) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong Number");
        }
    }
}
*/