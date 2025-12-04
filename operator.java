public class operator{


    void sum(int a , int b)
    {
        System.out.println(a+b);
    }

    void mul(int a , int b)
    {
        System.out.println(a*b);
    }


    void sub(int a , int b)
    {
        System.out.println(a-b);
    }

    void div(int a , int b)
    {
        System.out.println(a/b);

}

    public static void main(String args[])
    {
        operator obj1 =new operator();
        obj1.sum(20,30);
        obj1.mul(5,5);
        obj1.sub(10,20);
        obj1.div(10,2);

    }
}