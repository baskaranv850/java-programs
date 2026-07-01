package loops;

public class UniqueDigitCount1 {
    public static void main(String[] args) {
        int num = 233445;
        int[] unique = new int[10];
        int count = 0;
        while(num>0){
            int rem = num%10;
            if (unique [rem] == 0){
                unique [rem] = 1;
                count++;
            }
            num = num/10;
        }
        System.out.println("unique digit count is "+ count);
    }
}
