package oopspackage;

import java.util.Scanner;
public class ContructorDemo {
    public ContructorDemo(int a,int b,int c){
        System.out.println(a+b+c);
    }
    public ContructorDemo(int a,int b){
        System.out.println(a+b);
    }
    public void display(){
        System.out.println("Display");
    }
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("entet the number");
        int a=sc.nextInt();
        int b= sc.nextInt();
        int c=sc.nextInt();
        ContructorDemo ob=new ContructorDemo(a,b);
        ob.display();

    }
}
//Package
// Access modifier- public,private-same package,protected-same package,subclass
//exception is problem and solving is handling
