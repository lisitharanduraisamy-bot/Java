import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int q = scan.nextInt();

        long[][] a = new long[n][3];
        long total = 0;

        for (int i = 0; i < n; i++) {
            a[i][0] = scan.nextLong();
            a[i][1] = scan.nextLong();
            a[i][2] = scan.nextLong();

            total += a[i][1] - a[i][0] + 1;
        }

        HashMap<Long, ArrayList<Long>> map = new HashMap<>();
        HashMap<Long, Integer> index = new HashMap<>();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < q; i++) {
            long x = scan.nextLong();
            long strength = scan.nextLong();

            if (!map.containsKey(x)) {
                ArrayList<Long> list = new ArrayList<>();

                for (int j = 0; j < n; j++) {
                    if (a[j][0] <= x && a[j][1] >= x) {
                        list.add(a[j][2]);
                    }
                }

                Collections.sort(list);
                map.put(x, list);
                index.put(x, 0);
            }

            ArrayList<Long> list = map.get(x);
            int k = index.get(x);

            while (k < list.size() && list.get(k) < strength) {
                total--;
                k++;
            }

            index.put(x, k);

            if (i > 0) {
                result.append(" ");
            }

            result.append(total);
        }

        System.out.println(result);
        scan.close();
    }
}
