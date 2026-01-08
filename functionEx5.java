public class Store{
    void getsoap( int money)
    {
        System.out.println(money);
        System.out.println("soap purchesed");
    }

    public static void main(String args[])
    {
        Store obj1 = new Store();
        obj1.getsoap(20);
    }
}