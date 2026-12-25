
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int t = scan.nextInt();

        while (t-- > 0) {
            int n = scan.nextInt();
            long[] a = new long[n];

            for (int i = 0; i < n; i++) {
                a[i] = scan.nextLong();
            }

            if (n < 3) {
                System.out.println(-1);
                continue;
            }

            long end1 = a[0];
            long best1 = a[0];

            long end2 = Long.MIN_VALUE / 2;
            long best2 = Long.MIN_VALUE / 2;

            long end3 = Long.MIN_VALUE / 2;

            for (int i = 1; i < n; i++) {
                end3 = Math.max(best2, end3) + a[i];
                end3 = Math.max(end3, best2 + a[i]);

                long newEnd2 = Math.max(best1 + a[i], end2 + a[i]);
                long newBest2 = Math.max(best2, newEnd2);

                long newEnd3 = Math.max(best2 + a[i], end3);

                end1 += a[i];

                best1 = Math.max(best1, end1);

                end2 = newEnd2;
                best2 = newBest2;
                end3 = newEnd3;
            }

            System.out.println(end3);
        }

        scan.close();
    }
}
