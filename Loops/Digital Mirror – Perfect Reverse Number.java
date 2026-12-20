
import java.util.Scanner;

public class DigitalMirror {

    static long reverse(long n) {
        long rev = 0;

        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }

        return rev;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long n = sc.nextLong();

        if (n <= 0) {
            System.out.println("Enter a positive number");
            sc.close();
            return;
        }

        long reversed = reverse(n);

        long square1 = n * n;
        long square2 = reversed * reversed;

        System.out.println("Original Square: " + square1);
        System.out.println("Reversed Square: " + square2);

        if (reverse(square1) == square2) {
            System.out.println("Digital Mirror Number");
        } else {
            System.out.println("Not a Digital Mirror Number");
        }

        sc.close();
    }
}
