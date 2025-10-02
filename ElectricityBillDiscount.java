package Week1;

public class ElectricityBillDiscount {
    public static void main(String[] args) {
        int bill=1500;
        int discount;
        if (bill>=1000){
            System.out.println("Bill "+bill);
            discount=bill*10/100;
            System.out.println("Discount "+discount);
            bill=bill-discount;
            System.out.println("final amount to be paid"+bill);
        } else if (bill>=500 && bill<1000) {
            System.out.println("Bill "+bill);
            discount=bill*5/100;
            System.out.println("Discount "+discount);
            bill=bill-discount;
            System.out.println("final amount to be paid  "+bill);

        }


        else {
            System.out.println("final amount to be paid "+bill);
        }
    }
}
