
import java.util.Scanner;

public class DigitalThief {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int sum = 0;

        System.out.println("Enter " + (n - 1) + " numbers:");

        for (int i = 1; i < n; i++) {
            int num = sc.nextInt();
            sum += num;
        }

        int expectedSum = n * (n + 1) / 2;

        int stolen = expectedSum - sum;

        System.out.println("Stolen Number: " + stolen);

        sc.close();
    }
}
