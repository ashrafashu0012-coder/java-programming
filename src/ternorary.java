import java.util.Scanner;
public class ternorary {
    public static <string> void main(String[] args){
        int  n;

        Scanner as=new Scanner(System.in);
        IO.println("enter year");
        n=as.nextInt();

    string result= (string) ((n%4==0)
               ?  "leap year"
            : "not year");
IO.println(result);
as.close();
    }
}
