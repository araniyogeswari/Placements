
public class CelebrityProblem {

    static int findCelebrity(int[][] arr) {
        int n = arr.length;

        int a = 0;
        int b = n - 1;

        while (a < b) {
            if (arr[a][b] == 1) {
                a++;
            } else {
                b--;
            }
        }

        int candidate = a;

        for (int i = 0; i < n; i++) {
            if (i != candidate) {
                if (arr[candidate][i] == 1 ||
                    arr[i][candidate] == 0) {
                    return -1;
                }
            }
        }

        return candidate;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {0, 1, 1},
            {0, 0, 1},
            {0, 0, 0}
        };

        int result = findCelebrity(arr);

        if (result == -1)
            System.out.println("No Celebrity");
        else
            System.out.println("Celebrity = " + result);
    }
}
