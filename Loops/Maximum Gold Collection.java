
import java.util.Scanner;

public class main {
    static int m, n;
    static int[][] gold;
    static boolean[][] visited;
    static int maxGold = 0;

    static int dfs(int r, int c) {
        if (r < 0 || c < 0 || r >= m || c >= n ||
            gold[r][c] == 0 || visited[r][c]) {
            return 0;
        }

        visited[r][c] = true;

        int up = dfs(r - 1, c);
        int down = dfs(r + 1, c);
        int left = dfs(r, c - 1);
        int right = dfs(r, c + 1);

        visited[r][c] = false;

        return gold[r][c] + Math.max(
            Math.max(up, down),
            Math.max(left, right)
        );
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        m = scan.nextInt();
        n = scan.nextInt();

        gold = new int[m][n];
        visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                gold[i][j] = scan.nextInt();
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (gold[i][j] > 0) {
                    maxGold = Math.max(maxGold, dfs(i, j));
                }
            }
        }

        System.out.println(maxGold);
        scan.close();
    }
}
