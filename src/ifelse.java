import java.util.Scanner;
public class ifelse {
    public static void main(String[] args){
        int n;
        Scanner as=new Scanner(System.in);

        IO.print("enter number");
        n=as.nextInt();
        if(n%4==0){
            IO.println("leap year");
        }
        else{
            IO.println("not leap year");
        }
    }
}
