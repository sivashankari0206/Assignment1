package Week1;

public class BankBalance {
    public static void main(String[] args) {
        int balance=250;
        if(balance>0){
            System.out.println("Positive Balance");
        }if(balance<0){
            System.out.println("Overdraft Balance");
        }if(balance==0) {
            System.out.println("Zero Balance");
        }
    }
}