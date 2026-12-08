
public class SubArray20 {
    public static void main(String[] args) {
        int[] a = {1, 3, 5, 2, 2};

        for (int i = 0; i < a.length; i++) {
            int left = 0, right = 0;

            for (int j = 0; j < i; j++) {
                left += a[j];
            }

            for (int j = i + 1; j < a.length; j++) {
                right += a[j];
            }

            if (left == right) {
                System.out.println("Equilibrium index: " + i);
                return;
            }
        }

        System.out.println("No equilibrium index");
    }
}
