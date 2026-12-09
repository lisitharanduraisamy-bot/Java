
import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int[] arr = new int[n];

        HashMap<Integer, Integer> map = new HashMap<>();

        int max = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();

            int value = arr[i] - Math.min(i, n - 1 - i);

            int count = map.getOrDefault(value, 0) + 1;
            map.put(value, count);

            max = Math.max(max, count);
        }

        System.out.println(n - max);

        scan.close();
    }
}
