import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String n = scan.next();
        String k = scan.next();

        int len = n.length();
        String ans = "";

        for (int mask = 1; mask < (1 << len); mask++) {
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < len; i++) {
                if ((mask & (1 << i)) != 0) {
                    sb.append(n.charAt(i));
                }
            }

            String s = sb.toString();

            if (s.charAt(0) == '0') {
                continue;
            }

            if (s.length() > k.length() ||
                (s.length() == k.length() && s.compareTo(k) > 0)) {

                if (ans.isEmpty() ||
                    s.length() < ans.length() ||
                    (s.length() == ans.length() && s.compareTo(ans) < 0)) {
                    ans = s;
                }
            }
        }

        System.out.println(ans.isEmpty() ? -1 : ans);
    }
}
