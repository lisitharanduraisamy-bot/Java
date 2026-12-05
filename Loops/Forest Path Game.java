
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int m = scan.nextInt();

        if (Math.min(n, m) % 2 == 1) {
            System.out.println("Elara");
        } else {
            System.out.println("Thorne");
        }

        scan.close();
    }
}
