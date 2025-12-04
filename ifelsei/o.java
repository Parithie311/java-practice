import java.lang.System;
import java.util.Scanner;
class ifelsei{
    public static void main(String args[])
    {
        Scanner num = new Scanner(System.in);
        int a = num.nextInt();
        int b = num.nextInt();

    if(a<b)
    {
        System.out.print("b is greater");
    }
    else{
        System.out.print("a is greater");
    }
    }
}