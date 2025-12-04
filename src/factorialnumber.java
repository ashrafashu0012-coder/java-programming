import java.util.Scanner;
public class factorialnumber {
    public static void main(String[] args){
        int n,fact=1;
        Scanner obj=new Scanner (System.in);
         IO.println("enter number");
         n=obj.nextInt();
            while(n>0){
                fact=fact*n;
                n--;
            }
            IO.println(fact);
    }
}

