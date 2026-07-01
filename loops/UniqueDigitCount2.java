package loops;

public class UniqueDigitCount2 {
    public static void main(String[] args) {
        int num = 233445;
        int[] freq = new int[10];


        while (num > 0) {
            int rem = num % 10;
            freq[rem]++;
            num = num / 10;
        }

        int count = 0;

        for (int i = 0; i < 10; i++) {
            if (freq[i] == 1) {
                count++;
            }
        }

        System.out.println("Non-repeated unique digit count = " + count);
    }
    }

