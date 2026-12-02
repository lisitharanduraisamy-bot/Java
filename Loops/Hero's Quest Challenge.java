
import java.util.Scanner;
import java.util.Arrays;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int s = scan.nextInt();
        int n = scan.nextInt();

        int[][] a = new int[n][2];

        for (int i = 0; i < n; i++) {
            a[i][0] = scan.nextInt();
            a[i][1] = scan.nextInt();
        }

        Arrays.sort(a, (x, y) -> x[0] - y[0]);

        for (int i = 0; i < n; i++) {
            if (s <= a[i][0]) {
                System.out.println("NO");
                return;
            }
            s += a[i][1];
        }

        System.out.println("YES");
    }
}
