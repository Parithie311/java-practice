import java.lang.System;
import java.util.Scanner;

class size{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);

        int size = scan.nextInt();

        int[] jack= new int[size];

        for(int i=1;i<=size-1;i=i+1)
        {
            jack[i]=scan.nextInt();
            
        }
    }
}