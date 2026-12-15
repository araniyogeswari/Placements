public class MaximumSubarraySumAfterOneDeletion {
    public static void main(String[] args) {
        int[] arr = {1, -2, 0, 3};
        int noDeletion = arr[0];
        int oneDeletion = Integer.MIN_VALUE;
        int answer = arr[0];

        for (int i = 1; i < arr.length; i++) {
            int newOneDeletion = noDeletion;
            if (oneDeletion != Integer.MIN_VALUE) {
                newOneDeletion = Math.max(newOneDeletion, oneDeletion + arr[i]);
            }
            noDeletion = Math.max(arr[i], noDeletion + arr[i]);
            oneDeletion = newOneDeletion;
            answer = Math.max(answer, Math.max(noDeletion, oneDeletion));
        }
        System.out.println("Maximum Sum After At Most One Deletion: " + answer);
    }
}
