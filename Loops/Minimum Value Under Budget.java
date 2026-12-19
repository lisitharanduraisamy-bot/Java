import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        String s = scan.next();
        int cash = scan.nextInt();
        int a = scan.nextInt();
        int b = scan.nextInt();

        int zeros = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '0') {
                zeros++;
            }
        }

        int ones = n - zeros;
        int maxFlips = cash / b;
        int maxSwaps = cash / a;

        int best = Integer.MAX_VALUE;
        long mod = 1000000007L;

        for (int i = 0; i <= n; i++) {
            int cost = 0;

            if (i > zeros) {
                int need = i - zeros;
                cost = need * b;
            } else {
                int need = zeros - i;
                cost = Math.min(need * b, need * a);
            }

            if (cost <= cash) {
                int remainingZeros = i;
                long value = 0;

                for (int j = 0; j < n; j++) {
                    value = (value * 2) % mod;
                    if (j >= n - remainingZeros) {
                        value = (value + 0) % mod;
                    } else {
                        value = (value + 1) % mod;
                    }
                }

                best = (int) Math.min(best, value);
            }
        }

        System.out.println(best);
        scan.close();
    }
}
