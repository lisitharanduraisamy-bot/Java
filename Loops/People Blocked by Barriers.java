
import java.util.*;

public class Main {
    public static int countBlocked(int[][] barrier) {
        TreeSet<Integer> set = new TreeSet<>();

        for (int i = 0; i < barrier.length; i++) {
            int x = barrier[i][0];
            int d = barrier[i][2];

            for (int j = x; j <= x + d; j++) {
                set.add(j);
            }
        }

        return set.size();
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int[][] barrier = new int[n][3];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                barrier[i][j] = scan.nextInt();
            }
        }

        System.out.println(countBlocked(barrier));
    }
}
