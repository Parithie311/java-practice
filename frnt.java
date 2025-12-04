import java.lang.System;
import java.util.Scanner;
class frnt{
    public static void main(String args[])
    {
        Scanner scan= new Scanner(System.in);
        int a = scan.nextInt();
        System.out.println("num1");
        int b = scan.nextInt();
        System.out.println("num2");

        for(int i=a;i<=b;i=i+1)
        {
            System.out.println(i);
        }
    }
}