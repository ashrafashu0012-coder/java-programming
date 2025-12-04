import java .util.Scanner;
public class switchinputingformula {
    public static void main(String[] args){
        int choice;
        Scanner obj=new Scanner(System.in);
        IO.println("enter the choice ");
        choice = obj.nextInt();
        switch(choice){
            case 1:
                int a,b,c;
                IO.println("enter the first number");
                a=obj.nextInt();
                IO.println("enter the second number");
                b=obj.nextInt();
                c=a+b;
                IO.println(c);
                break;
            case 2:
                int n;
                IO.println("enter the number");
                n= obj.nextInt();
                if(n%2==0){
                    IO.println("even number");
                }
                else{
                    IO.println("odd number");
                }
                break;
            case 3:
                int year;
                IO.println("enter the year");
                year= obj.nextInt();
                if(year%4==0){
                    IO.println("leap year");
                }
                else{
                    IO.println("not leap year");
                }
                break;
            default:IO.println("not available");

        }

    }
}
