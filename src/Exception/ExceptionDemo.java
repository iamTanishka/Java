package Exception;

import java.util.Scanner;
//try,catch,finally,throw,thows
public class ExceptionDemo {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        try{
            int a= sc.nextInt();
            int b= sc.nextInt();
            System.out.println(a*b);
            System.out.println(a/b);
        }
        catch(Exception e){
            System.out.println(e);
        }
       // System.out.println(88/0);
        System.out.println("rest of the code");
    }
}
