import java.lang.System;
import java.util.Scanner;
class avrg{
    public static void main(String args[])
    {
        Scanner marks = new Scanner(System.in);
        int s1=marks.nextInt();
        int s2=marks.nextInt();
        int s3=marks.nextInt();
        int s4=marks.nextInt();
        int s5=marks.nextInt();
        if(s1+s2+s3+s4+s5<35){
            System.out.print("you need ectra class");
        }
        else if(s1+s2+s3+s4+s5>35 && s1+s2+s3+s4+s5<50){
            System.out.print("need concentration");
        }
        else{
            System.out.print("good to go");
        }
    }
}