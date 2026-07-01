package loops;

public class DigitCount {
    public static void main(String[] args) {
        int num = 252;
        int count = 0;
        if(num==0){
            System.out.println("number of digit is 1");
        }
        while(num!=0){
            num = num/10;
            count++;
        }
        System.out.println("number of digit is "+count);
    }
}
