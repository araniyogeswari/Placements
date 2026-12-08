public class Mathematical28 {
    public static void main(String[] args) {
        int n = 28;
        int sum = n > 1 ? 1 : 0;

        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                sum += i;

                if (i != n / i) sum += n / i;
            }
        }

        if (n > 1 && sum == n)
            System.out.println("Perfect Number");
        else
            System.out.println("Not Perfect Number");
    }
}
