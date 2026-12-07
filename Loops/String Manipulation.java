
import java.util.Scanner;
import java.util.Arrays;

public class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String str = scan.next();
        int k = scan.nextInt();

        StringBuilder result = new StringBuilder();

        int block = 0;

        for (int i = 0; i < str.length(); i += k) {
            int end = Math.min(i + k, str.length());

            char[] arr = str.substring(i, end).toCharArray();
            Arrays.sort(arr);

            if (block % 2 == 1) {
                for (int j = arr.length - 1; j >= 0; j--) {
                    result.append(arr[j]);
                }
            } else {
                for (int j = 0; j < arr.length; j++) {
                    result.append(arr[j]);
                }
            }

            block++;
        }

        System.out.println(result);
        scan.close();
    }
}
