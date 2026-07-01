package NumberBased;
import java.util.Scanner;
public class DigitSumOption {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.print("Enter option (1 for Even, 2 for Odd): ");
        int opt = sc.nextInt();
        int sum = 0;
        while (num > 0) {
            int rem = num % 10;
            if (opt == 1) {
                if (rem % 2 == 0) {
                    sum = sum + rem;
                }
            }
            if (opt == 2) {
                if (rem % 2 != 0) {
                    sum = sum + rem;
                }
            }
            num = num / 10;
        }
        System.out.println("Sum = " + sum);
    }
}
