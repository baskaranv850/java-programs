package loops;

public class PrimeInRange {
    public static void main(String[] args) {

        int start = 1;
        int end = 20;
        int count = 0;

        for (int num = start; num <= end; num++) {

            int factors = 0;

            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    factors++;
                }
            }

            if (factors == 2) {
                count++;
            }
        }

        System.out.println("Number of Prime Numbers = " + count);
    }
}
