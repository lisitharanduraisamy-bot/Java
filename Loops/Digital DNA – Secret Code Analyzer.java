
import java.util.Scanner;

public class DigitalDNA {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Password: ");
        String s = sc.nextLine();

        boolean upper = false;
        boolean lower = false;
        boolean digit = false;

        int sum = 0;
        int vowels = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isUpperCase(ch))
                upper = true;

            if (Character.isLowerCase(ch))
                lower = true;

            if (Character.isDigit(ch))
                digit = true;

            if (Character.isDigit(ch))
                sum += ch - '0';

            if ("aeiouAEIOU".indexOf(ch) != -1)
                vowels++;
        }

        if (upper && lower && digit && sum == vowels * 2) {
            System.out.println("Digital DNA Detected!");
        } else {
            System.out.println("Not a Digital DNA");
        }

        sc.close();
    }
              }
