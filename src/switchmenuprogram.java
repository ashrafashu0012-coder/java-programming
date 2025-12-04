public class switchmenuprogram {
    public static void main(String[]args){
        int choice=1;
        switch(choice){
            case 1:
                IO.println("chawal");
                IO.println("daal");
                IO.println("sabji");
                break;
            case 2:
                int n=8;
                if(n%2==0){
                    IO.println("even number");
                }
                else{
                    IO.println("odd number");
                }
                break;
            case 3:
                int year=2005;
                if(year%4==0){
                    IO.println("leap year");
                }
                else{
                    IO.println("not leap year");
                }
                break;
            case 4:
                int a=90,b=67;
                if(a>b){
                    IO.println("a is largest");
                }
                else{
                    IO.println("b is largest");
                }
                break;

            default:IO.println("not available");
        }
    }
}
