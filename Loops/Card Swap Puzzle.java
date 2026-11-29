import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int t = scan.nextInt();

        while (t-- > 0) {
            String s = scan.next();

            int count = 0;

            if (s.charAt(0) != 'a') count++;
            if (s.charAt(1) != 'b') count++;
            if (s.charAt(2) != 'c') count++;

            if (count == 0 || count == 2) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
                  }
