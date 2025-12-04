import java.lang.System;
import java.util.Scanner;
class cc{
    public static void main(String args[])
    {
        int a = 34;
        int b = 10;
        int c = 4;
    
    if((a>b && a>c)&&(b>c)) 
    {
      System.out.print(a+ ","+ b +","+c);
    }
     else if((b>a && b>c)&&(c>a))
    {
       System.out.print(b+ ","+ c +","+a);
    }
     else if((c>a && c>b)&&(a>b))
    {
        System.out.print(c+ ","+ a +","+b);
    }
    else
    {
        System.out.print("0");
    }
    
  }
}