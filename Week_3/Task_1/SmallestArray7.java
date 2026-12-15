public class SmallestArray7 {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 2, 4, 3};
        int target = 7;
        int minLength = Integer.MAX_VALUE;

        int start = 0;
        int end = -1;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;

            for (int j = i; j < arr.length; j++) {
                sum += arr[j];

                if (sum > target) {
                    if (j - i + 1 < minLength) {
                        minLength = j - i + 1;
                        start = i;
                        end = j;
                    }
                    break;
                }
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println("No subarray found");
        } else {
            System.out.println("Minimum Length: " + minLength);
            System.out.print("Subarray: ");

            for (int i = start; i <= end; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}