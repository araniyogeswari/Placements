
public class PositiveNegativeZero {
    public static void main(String[] args) {
        int[] arr = {1, -2, 0, 3, -4, 0};

        int positive = 0;
        int negative = 0;
        int zero = 0;

        for (int x : arr) {
            if (x > 0) {
                positive++;
            } else if (x < 0) {
                negative++;
            } else {
                zero++;
            }
        }

        System.out.println("Positive = " + positive);
        System.out.println("Negative = " + negative);
        System.out.println("Zero = " + zero);
    }
}
