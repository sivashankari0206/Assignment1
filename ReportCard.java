package Week1;

public class ReportCard {
    public static void main(String[] args) {
        int marks=45;
        if(marks<=100 &&marks>=90){
            System.out.println("A");
        }if(marks<90 &&marks>=75){
            System.out.println("B");
        }if (marks<75 && marks>=50){
            System.out.println("C");
        }if(marks<50){
            System.out.println("Fail");

        }
    }
}