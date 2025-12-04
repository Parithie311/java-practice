import java.lang.System;
import java.util.Scanner;
class score{
    public static void main(String args[])
    {
       Scanner mark = new Scanner(System.in);
       int a = mark.nextInt();
        if(a<50){
            System.out.print("need to improve");
        }
        else if(a>50 && a<70){
            System.out.print("good mark");
        }
        else{
            System.out.print("excellent mark");
        }
    }
}