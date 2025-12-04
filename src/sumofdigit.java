import java.util.Scanner;
public class sumofdigit {
    public static void main(String[] args){
        int n,rem,sum=0;
        Scanner obj=new Scanner(System.in);
        IO.println("enter number");
        n=obj.nextInt();
        while(n>0){
            rem=n%10;
            sum=sum+rem;
            n=n/10;
        }
        IO.println(sum);
    }
}
