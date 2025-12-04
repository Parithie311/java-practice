public class opp{

    int a=10;
    int b=20;

    void sum()
    {
        System.out.println(a+b);
    }

    void mul()
    {
        System.out.println(a*b);
    }
   
   
   
    public static void main(String args[])
    {
        opp  obj1 = new opp();
        
        obj1.sum();
        obj1.mul();
    }
}