
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String str1 = scan.next();
        String str2 = scan.next();

        if (!(str1 + str2).equals(str2 + str1)) {
            System.out.println("");
        } else {
            int gcd = gcd(str1.length(), str2.length());
            System.out.println(str1.substring(0, gcd));
        }
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
