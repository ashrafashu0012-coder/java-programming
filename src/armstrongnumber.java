import java.util.Scanner;
public class armstrongnumber {
    public static void main(String[]args){
        int n,rem,arm=0,orig;
        Scanner as=new Scanner(System.in);
        IO.println("enter number");
        n=as.nextInt();
        orig=n;
            while(n>0){
                rem=n%10;
                arm=arm+rem*rem*rem;
                n=n/10;
            }
            if(arm==orig){
                IO.println("armstrong number");
            }
            else{
                IO.println("not armstrong number");
            }
    }
}
