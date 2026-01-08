import java.util.Scanner;
public class FunctionEx8{

    String passorfail(int score)
    {
        if(score>35)
        {
            return "Pass";
        }
        else{
            return "Fail";
        }
        
    }
    
    public static void main(String args[])
    {
       Scanner scan = new Scanner(System.in);
       int total_mark = scan.nextInt();
       FunctionEx8 obj1 = new FunctionEx8();
       String result=obj1.passorfail(total_mark);
       System.out.println(result);

    }
}