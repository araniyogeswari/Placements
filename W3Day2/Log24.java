public class Log24 {
    public static void main(String[] args) {
        int n = 32;
        int temp = n;
        if (temp <= 0) {
            System.out.println("Not a Power of 2");
            return;
        }
        while (temp % 2 == 0) {
            temp = temp / 2;
        }
        if (temp == 1) {
            System.out.println("Power of 2");
        } else {
            System.out.println("Not a Power of 2");
        }
    }
}