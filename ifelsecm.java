import java.lang.System;
import java.util.Scanner;
class ifelsecm{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        String f1 = scan.nextLine();
        String f2 = scan.nextLine();


    if(f1.equals(f2))
    {
        System.out.print("it is equal");
    }
    else{
        System.out.print("it is not true"); 
    }
}
}