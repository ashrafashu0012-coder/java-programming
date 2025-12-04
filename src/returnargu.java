import java.util.Scanner;
public class returnargu {
    public static void main(String[] args){
        returnargu obj=new returnargu();
        int a,b,p;
        Scanner as=new Scanner(System.in);
        a= as.nextInt();
        b=as.nextInt();
        p=obj.sum(a,b);
        IO.println(p);

    }
    int sum(int a,int b){
        int c=a+b;
        return c;
    }
}
