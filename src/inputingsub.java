import java.util.Scanner;
public class inputingsub {
    public static void main(String[] args){
        int a,b,c;
        Scanner ob=new Scanner(System.in);
        IO.println("enter numbers");
        a=ob.nextInt();
        b=ob.nextInt();
        c=a-b;
        IO.println(c);
    }
}
