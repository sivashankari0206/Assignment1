package Week2;

public class Count {
    public static void main(String[] args) {
        int arr[]={5,-3,0,12,-9,0,7};
        int pos=0,neg=0,zero=0;
        for (int i:arr){
            if (i>0){
                pos ++;

            } else if (i==0) {
                zero++;
            } else if (i<=0) {
                neg++;
            }
        } System.out.println("Psitive"+" "+pos);
        System.out.println("Zero"+" "+zero);
        System.out.println("Negative"+" "+neg);
    }
}
