public class MaximumProductSubarray {
    public static void main(String[] args) {
        int[] arr = {2, 3, -2, 4};
        int maxProduct = arr[0], minProduct = arr[0], answer = arr[0];

        for (int i = 1; i < arr.length; i++) {
            int value = arr[i];
            if (value < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }
            maxProduct = Math.max(value, maxProduct * value);
            minProduct = Math.min(value, minProduct * value);
            answer = Math.max(answer, maxProduct);
        }
        System.out.println("Maximum Product Subarray: " + answer);
    }
}
