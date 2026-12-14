
import java.util.Scanner;

public class TimeTravel {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        int reverse = 0;

        while (temp > 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp /= 10;
        }

        int sum = n + reverse;

        int original = sum;
        int rev = 0;

        while (original > 0) {
            int digit = original % 10;
            rev = rev * 10 + digit;
            original /= 10;
        }

        System.out.println("Reverse: " + reverse);
        System.out.println("Sum: " + sum);

        if (sum == rev) {
            System.out.println("Time-Travel Number");
        } else {
            System.out.println("Not a Time-Travel Number");
        }

        sc.close();
    }
        }
