
import java.util.Arrays;
import java.util.Scanner;

public class VampireNumber {

    static boolean sameDigits(int a, int b, int c) {

        char[] x = ("" + a + b).toCharArray();
        char[] y = String.valueOf(c).toCharArray();

        Arrays.sort(x);
        Arrays.sort(y);

        return Arrays.equals(x, y);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        String s = String.valueOf(n);

        if (n <= 0 || s.length() % 2 != 0) {
            System.out.println("Not a Vampire Number");
            sc.close();
            return;
        }

        int half = s.length() / 2;
        boolean found = false;

        for (int i = 10; i <= 9999; i++) {

            if (i >= Math.pow(10, half)) break;

            if (n % i == 0) {

                int j = n / i;

                if (String.valueOf(j).length() == half &&
                    sameDigits(i, j, n) &&
                    i % 10 != 0 || false) {

                    System.out.println("Vampire Number!");
                    System.out.println("Fangs: " + i + " and " + j);

                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Not a Vampire Number");
        }

        sc.close();
    }
}
