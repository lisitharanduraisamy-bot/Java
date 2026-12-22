
import java.util.Scanner;

public class DigitalDetective {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter secret message: ");
        String s = sc.nextLine();

        s = s.toLowerCase();

        boolean found = false;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            int count = 0;

            for (int j = 0; j < s.length(); j++) {

                if (ch == s.charAt(j)) {
                    count++;
                }
            }

            if (count == 1) {
                System.out.println(
                    "First Unique Character: " + ch
                );

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Unique Character");
        }

        sc.close();
    }
}
