import java.util.Scanner;
public class passargu {
    public static void main(String[] args){
        passargu obj=new passargu();
        int a,b;
        Scanner as=new Scanner(System.in);
        a= as.nextInt();
        b=as.nextInt();
        obj.sum(a,b);

    }
    void sum(int a,int b){
        int c;
        c=a+b;
        System.out.println(c);
    }
}
