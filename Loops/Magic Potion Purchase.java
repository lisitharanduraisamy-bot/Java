
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int k = scan.nextInt();
        int n = scan.nextInt();
        int w = scan.nextInt();

        int total = k * w * (w + 1) / 2;

        int borrow = total - n;

        System.out.println(Math.max(0, borrow));
    }
}
