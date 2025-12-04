import java.lang.System;
import java.util.Scanner;


class array{
    public static void main(String args[])
    {
        int[] hi  = new int[10];
        Scanner scan = new Scanner(System.in);
        for(int i=0;i<=9;i=i+1)
        {
           hi [i]=scan.nextInt();
        }
        System.out.print(hi);
       
    }
}