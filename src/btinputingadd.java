import java.util.Scanner;
public class btinputingadd {
    public static void main(String[] args){
        int a,b,c;
        Scanner obj=new Scanner(System.in);
        IO.println("enter first number");
        a=obj.nextInt();
        IO.println("enter second number");
        b=obj.nextInt();
        c=a+b;
        IO.println(c);

    }
}
