import java.util.Scanner;
public class reversenumber {
    public static void main(String[] args){
        int n,rem,rev=0;
        Scanner obj=new Scanner(System.in);
        IO.println("enter the number");
        n=obj.nextInt();
                while(n>0){
                    rem=n%10;
                    rev=rev*10+rem;
                    n=n/10;
                }
                IO.println(rev);
    }
}
