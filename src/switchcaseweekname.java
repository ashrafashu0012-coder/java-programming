public class switchcaseweekname {
    public static void main(String[] args){
        int choice=6;
        switch(choice){
            case 1:
                IO.println("monday");
                break;
            case 2:
                IO.println("tuesday");
                break;
            case 3:
                IO.println("wednesday");
                break;
            case 4:
                IO.println("thrusday");
                break;
            case 5:
                IO.println("friday");
                break;
            case 6:
                IO.println("saturday");
                break;
            case 7:
                IO.println("sunday");
                break;
            default:IO.println("not available");
        }
    }
}
