public class FunctionEx4{

    int apple_price = 20;
    int apple_count = 5;
      
    void total_money()
    {
        System.out.println(apple_price * apple_count);
    }
    

    public static void main(String args[])
    {
        FunctionEx4 obj1 = new FunctionEx4();
        obj1.total_money();
    }
}