
import java.util.Scanner;

public class SpyNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        int sum = 0;
        int product = 1;

        if (n <= 0) {
            System.out.println("Enter a positive number");
            return;
        }

        while (temp > 0) {

            int digit = temp % 10;

            sum += digit;
            product *= digit;

            temp /= 10;
        }

        System.out.println("Sum = " + sum);
        System.out.println("Product = " + product);

        if (sum == product) {
            System.out.println("Spy Number");
        } else {
            System.out.println("Not a Spy Number");
        }

        sc.close();
    }
}
