class MajorityElement {
    public static void main(String[] args) {
        int[] arr = {3, 3, 4, 2, 3, 3, 3};
        int candidate = 0;
        int count = 0;
        for (int x : arr) {
            if (count == 0)
                candidate = x;
            if (x == candidate)
                count++;
            else
                count--;
        }
        count = 0;
        for (int x : arr) {
            if (x == candidate)
                count++;
        }
        if (count > arr.length / 2)
            System.out.println(candidate);
        else
            System.out.println("No Majority Element");
    }
}
