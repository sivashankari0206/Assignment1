package Week1;

public class RobotAssitant {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        int op = 1;
        if (op == 1) {
            System.out.println("Addition " + (a + b));
        }
        if (op == 2) {
            System.out.println("Subtraction " + (a - b));
        }
        if (op == 3) {
            System.out.println("Multiplication " + (a * b));
        }
        if (op == 4) {
            System.out.println("Division " + (a / b));
        }
    }
}