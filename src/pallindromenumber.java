import java.util.Scanner;
public class pallindromenumber {
public static void main(String[] args){
    int n,rev=0,rem,orig;
    Scanner as=new Scanner(System.in);
    IO.println("enter number");
    n=as.nextInt();
    orig=n;
        while(n>0){
            rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        if(rev==orig){
            IO.println("pallindrome number");
        }
        else{
            IO.println("not pallindrome number");
        }

}
}
