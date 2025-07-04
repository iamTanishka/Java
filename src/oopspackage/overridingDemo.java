package oopspackage;

import java.util.Scanner;
public class overridingDemo {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(int a, double b) {
        return a + b;
    }

    void run() {
        System.out.println("running");
    }

//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        oopspackage.overridingDemo ob = new oopspackage.overridingDemo();
//        System.out.println(ob.add(sc.nextInt(), sc.nextInt()));
//        System.out.println(ob.add(56, 78, 6));
//        System.out.print(ob.add(8, 99.898));
}
class fun extends overridingDemo{
    @Override
    void run(){
        System.out.println("run");
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        fun ob2=new fun();
        overridingDemo ob=new overridingDemo();
        ob2.run();
        ob.run();
        System.out.println(ob.add(sc.nextInt(), sc.nextInt()));
        System.out.println(ob.add(56, 78, 6));
        System.out.print(ob.add(8, 99.898));
    }
}
