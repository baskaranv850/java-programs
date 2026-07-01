package Operators;

public class FindOddNumbers {
    public static void main(String[] args) {
        int count = 0;
        for( int i = 1;i <= 5;i++){
            if(i%2!=0)
                count++;{
                System.out.println("number of odd numbers = " + count);
            }
        }
    }
}
