
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int k = scan.nextInt();

        int mod = 10000;

        int[][] dp = new int[k + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            dp[1][i] = 1;
        }

        for (int len = 2; len <= k; len++) {
            for (int i = 1; i <= n; i++) {
                for (int j = i; j <= n; j += i) {
                    dp[len][j] = (dp[len][j] + dp[len - 1][i]) % mod;
                }
            }
        }

        int ans = 0;

        for (int i = 1; i <= n; i++) {
            ans = (ans + dp[k][i]) % mod;
        }

        System.out.println(ans);
    }
}
