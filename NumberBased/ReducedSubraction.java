package NumberBased;
import java.util.Scanner;
public class ReducedSubraction {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String num = sc.next();

        while (num.length() > 1) {

            String result = "";

            for (int i = 0; i < num.length() - 1; i++) {

                int first = num.charAt(i) - '0';
                int second = num.charAt(i + 1) - '0';

                int difference;

                if (first > second) {
                    difference = first - second;
                } else {
                    difference = second - first;
                }

                result = result + difference;
            }

            System.out.println("Output: " + result);

            num = result;
        }

        System.out.println("Final Output: " + num);
    }
}
