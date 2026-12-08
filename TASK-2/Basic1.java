
public class Basic1{
    public static void main(String[] args) {
        int n = 17;
        boolean prime = true;

        if (n <= 1) {
            prime = false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    prime = false;
                    break;
                }
            }
        }

        System.out.println(prime ? "Prime" : "Not Prime");
    }
}
/*
public class Main {
    public static void main(String[] args) {
        int n = 17;
        boolean prime = true;

        if (n <= 1) {
            prime = false;
        } else {
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    prime = false;
                    break;
                }
            }
        }

        System.out.println(prime ? "Prime" : "Not Prime");
    }
}
 */