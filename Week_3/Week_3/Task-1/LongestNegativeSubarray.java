public class LongestNegativeSubarray {
    public static void main(String[] args) {
        int[] arr = { -1, -2, -3, 4, -5, -6 };
        int maxLength = 0;
        int start = 0;
        int end = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                int j = i;
                while (j < arr.length && arr[j] < 0) {
                    j++;
                }

                if (j - i > maxLength) {
                    maxLength = j - i;
                    start = i;
                    end = j - 1;
                }
                i = j - 1;
            }
        }

        System.out.println("Longest Negative Length: " + maxLength);
        if (end == -1) {
            System.out.println("No negative subarray found");
        } else {
            System.out.print("Subarray: ");
            for (int i = start; i <= end; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
