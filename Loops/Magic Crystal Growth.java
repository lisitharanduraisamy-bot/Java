
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int x = scan.nextInt();
        int count = 0;

        while (x > 0) {
            count += x % 2;
            x = x / 2;
        }

        System.out.println(count);
    }
}
