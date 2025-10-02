package Week2;

public class Armstrong {
    public static void main(String[] args) {
     int n=153;
     int m=n,rem,sum=0;
   while(n>0){
      rem=n%10;
      sum=(sum)+rem*rem*rem;
      n=n/10;
   }

   if (sum==m){
       System.out.println(m+" Armstrong");
   }else {
       System.out.println(m+" non-Armstrong");
   }


    }
}
