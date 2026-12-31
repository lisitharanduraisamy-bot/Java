
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        long gcd = 0;

        for (int i = 0; i < n; i++) {
            long num = scan.nextLong();

            while (num != 0) {
                long temp = gcd % num;
                gcd = num;
                num = temp;
            }
        }

        System.out.println(gcd);
        scan.close();
    }
}
