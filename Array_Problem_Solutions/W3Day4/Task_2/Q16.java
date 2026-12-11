 class Q16 {
    public static void main(String[] args) {
        int[] arr = {8, 3, 1, 2};

        int n = arr.length;

        int sum = 0;
        int current = 0;

        for (int i = 0; i < n; i++) {
            sum += arr[i];
            current += i * arr[i];
        }

        int max = current;

        for (int i = 1; i < n; i++) {
            current = current + sum - n * arr[n - i];

            max = Math.max(max, current);
        }

        System.out.println(max);
    }
}
