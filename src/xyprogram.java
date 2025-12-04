import java.util.Scanner;
public class xyprogram {
public static void main(String[] args){
    int x,y,n;
    Scanner obj=new Scanner(System.in);
    IO.println("enter the values");
    x=obj.nextInt();
    y= obj.nextInt();
    n=obj.nextInt();
    if(n>0){
        IO.println(x+y);
    }
     else  {
       IO.println(x-y);
    }

}
}
