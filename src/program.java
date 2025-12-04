import java.util.Scanner;
public class program {
    public static void main(String[] args){
        int add,sub,mult,div,a,b;
        Scanner as=new Scanner(System.in);
        IO.println("enter the number");
        a=as.nextInt();
        b= as.nextInt();
         add=a+b;
         IO.println(add);
         sub=a-b;
         IO.println(sub);
         mult=a*b;
         IO.println(mult);
         div=a/b;
         IO.println(div);
    }
}
