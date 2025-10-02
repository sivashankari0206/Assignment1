package Week1;

public class Calendar {
    public static void main(String[] args) {
        int year=1800;
        if(year%100==0 && (year%400==0)){
            System.out.println("Leap year");
        }else {
            System.out.println("Not a Leap Year");
        }if ((year%100!=0)&&(year%4==0)){
            System.out.println("Leap Year");
        }
    }
}