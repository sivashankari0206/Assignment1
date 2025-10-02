package Week2;

public class ReverseNumber {
    public static void main(String[] args) {
        int a=12345;
        int rem = 0;
        while(a!=0){
            rem=a%10;
            System.out.print(rem);
            a=a/10;
        }

    }
}
