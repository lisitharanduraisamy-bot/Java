
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        long m = scan.nextLong();
        long limit = (long) Math.sqrt(m);
        long ans = Long.MAX_VALUE;

        for (long b = 2; b <= limit; b++) {
            long n = m;
            long digit = n % b;
            boolean valid = true;
            int count = 0;

            while (n > 0) {
                if (n % b != digit) {
                    valid = false;
                    break;
                }
                n /= b;
                count++;
            }

            if (valid && count >= 2) {
                ans = b;
                break;
            }
        }

        if (ans == Long.MAX_VALUE) {
            for (long d = limit; d >= 1; d--) {
                if (m % d == 0) {
                    long b = m / d - 1;

                    if (b > d) {
                        ans = b;
                        break;
                    }
                }
            }
        }

        System.out.println(ans == Long.MAX_VALUE ? -1 : ans);
        scan.close();
    }
}
