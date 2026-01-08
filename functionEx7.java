import java.util.Scanner;
public class Find{

    int evenorodd(int num)
    {
        if (num%2==0)
        {
            System.out.println("The number is even");
        }
        else{
            System.out.println("The number is odd");
        }
        
        return num;
    }

    public static void main(String args[])
    {
    
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        Find obj1 = new Find();
        obj1.evenorodd(number);
        
    }
}