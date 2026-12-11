 class Q12{
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 1, 4};

        int n = arr.length;

        if (n <= 1) {
            System.out.println(0);
            return;
        }

        int jumps = 0;
        int farthest = 0;
        int end = 0;

        for (int i = 0; i < n - 1; i++) {

            if (i > farthest)
                break;

            farthest = Math.max(farthest, i + arr[i]);

            if (i == end) {
                jumps++;
                end = farthest;

                if (end >= n - 1)
                    break;
            }
        }

        System.out.println(end >= n - 1 ? jumps : -1);
    }
}
