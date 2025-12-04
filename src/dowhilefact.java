import java.util.Scanner;
public class dowhilefact {
    public static void main(String[] args){
        int n,fact=1;
        Scanner as=new Scanner(System.in);
        IO.print("enter number");
        n=as.nextInt();

        do{
            fact=fact*n;
            n--;
        }while (n>0);
        IO.print(fact);
    }
}
