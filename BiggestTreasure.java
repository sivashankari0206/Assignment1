package Week1;

public class BiggestTreasure {
    public static void main(String[] args) {
        int a=100,b=50,c=75;
        if (a>b){
            if(a>c){
                System.out.println(a);
            }

        }
        if(b>a){
            if (b>c){
                System.out.println(b);
            }

        }if(c>a){
            if(c>b){
                System.out.println(c);
            }
        }

    }
}
