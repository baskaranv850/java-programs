package loops;

public class FabonacciNumbers {
    public static void main(String[] args) {
        int n = 7;
        int a = 0;
        int b = 1;
        int c = 0;

        if(n==0){
            System.out.println(a);
        }
        else if (n==1){
            System.out.println(b);
        }else {
        for(int i = 2;i<=7;i++){
            c = a + b;
            a = b;
            b = c;
        }}
        System.out.println(n+" fabonacci number is "+c);
    }
}
