import java.util.Scanner;
public class sumfoddnumber {
    public static void main(String[] args){
        int n,sum=0,i;

        Scanner as=new Scanner(System.in);
        IO.println("enter number");
        n=as.nextInt();
                for(i=1;i<=n;i++){
                    if(i%2!=0){
                        IO.print("odd numbers of the n  values::");
                        IO.println(i);
                        sum=sum+i;
                    }
                }
                IO.print("sum of odd numbers for n value=");
                IO.println(sum);


    }
}
