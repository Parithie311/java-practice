public class laptop{

    String name ="" ;
    String proc ="" ;
    int ram = 0;
    int price = 0;

    public static void main(String args[])
    {
        laptop lap1 = new laptop();
        lap1.name = "hpp";
        lap1.proc="snap";
        lap1.ram=6;
        lap1.price=30000;

        laptop lap2 = new laptop();
        lap2.name="leenova";
        lap2.proc="frfr";
        lap2.ram=9;
        lap2.price=50000;

        System.out.println(lap1.price);
        System.out.print(lap2.proc);
    }
}