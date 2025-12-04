import java.lang.System;
import java.util.Scanner;

class nl{
    public static void main(String args[])
    {
        for(int i=1; i<=10;i=i+1)
        {
            for(int j=1;j<=i;j=j+1)
            {
                System.out.print("#");
            }
            System.out.println();
        }
    }
}