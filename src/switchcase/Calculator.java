package switchcase;

import java.util.Scanner;
public class Calculator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the operation you want to perform");
        char A=sc.next().charAt(0);
        System.out.println("enter the element 1");
        int B=sc.nextInt();
        System.out.println("enter the element 2");
        int C=sc.nextInt();
        switch (A){
            case '+':{
                System.out.println(B+C);
                break;
            }
            case '-':{
                System.out.println(B-C);
                break;
            }
            case '*':{
                System.out.println(B*C);
                break;
            }
            case '%':{
                System.out.println(B%C);
                break;
            }
            case '/':{
                System.out.println(B/C);
                break;
            }
        }
    }
}
