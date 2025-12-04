import java.lang.System;
import java.util.Scanner;
class hello{
    public static void main(String args[])
    {
        Scanner hi = new Scanner(System.in);
        String a = hi.nextLine();
        int b = hi.nextInt();
        System.out.print("My name is ");
        System.out.println(a);
        System.out.print("My age is ");
        System.out.print(b);
    }
}