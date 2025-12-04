import java.util.Scanner;
public class functioninputing {
    public static void main(String[]args){
        functioninputing as= new functioninputing();
        as. sum();
    }
    void sum(){
        int a,b,c;
        IO.println("enter number");
        Scanner obj=new Scanner(System.in);
        a=obj.nextInt();
        b=obj.nextInt();
        c=a+b;
        IO.println(c);

    }
}
