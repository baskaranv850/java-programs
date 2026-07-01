package NumberBased;

public class MagicNumber {
    public static void main(String[] args) {
        int num = 252;
        while (num > 9) {
            int sum = 0;
            while (num > 0) {
                int rem = num % 10;
                sum = sum + rem;
                num = num / 10;
            }
            num = sum;
        }
        if (num == 1) {
            System.out.println(" It is Magic Number");
        } else {
            System.out.println(" It is Not a Magic Number");
        }
    }
}
