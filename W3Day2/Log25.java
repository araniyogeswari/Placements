public class Log25 {
    public static void main(String[] args) {
        int n = 50;
        int power = 1;
        while (power * 2 <= n) {
            power = power * 2;
        }
        System.out.println("Largest Power of 2 = " + power);
    }
}