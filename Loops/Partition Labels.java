import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int t = scan.nextInt();

        while (t-- > 0) {
            String s = scan.next();
            int[] last = new int[26];

            for (int i = 0; i < s.length(); i++) {
                last[s.charAt(i) - 'a'] = i;
            }

            int start = 0, end = 0;

            for (int i = 0; i < s.length(); i++) {
                end = Math.max(end, last[s.charAt(i) - 'a']);

                if (i == end) {
                    System.out.print((end - start + 1) + " ");
                    start = i + 1;
                }
            }
            System.out.println();
        }
        scan.close();
    }
}
