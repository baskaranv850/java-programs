package Operators;

public class FindOddEvenNumbers {
    public static void main(String[] args) {

        int evencount = 0;
        int oddcount = 0;

        for(int i = 1;i <=10;i++){

            if(i%2==0){
                evencount++;
            }
            else{
                oddcount++;
            }
        }
        System.out.println("number of evennumbers = "+ evencount);
        System.out.println("number of odd numbers = "+ oddcount);
    }
}
