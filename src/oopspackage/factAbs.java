package oopspackage;

import java.util.Scanner;
public class factAbs {
    void factorial(int a){
        int sum=1;
        for(int i=1; i<=a; i++){
            sum*=i;
        }
        System.out.println(sum);
    }
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        factAbs ob=new factAbs();
        System.out.print("enter the number");
        ob.factorial(sc.nextInt());
    }
}
