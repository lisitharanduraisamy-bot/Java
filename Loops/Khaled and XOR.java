
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int k = n / 2;

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }

        int maxXor = 0;

        for (int mask = 1; mask < (1 << n); mask++) {
            if (Integer.bitCount(mask) <= k) {
                int xor = 0;

                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        xor ^= a[i];
                    }
                }

                maxXor = Math.max(maxXor, xor);
            }
        }

        System.out.println(maxXor);
        scan.close();
    }
}
