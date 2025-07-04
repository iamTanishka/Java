package oopspackage;

public class OOPS {
    void eat(){
        System.out.println("eat");
    }

//    void run(){
//        System.out.println("Tanishka");
//    }
//    void fun(){
//        System.out.println("hehe");
//        run();
//    }
//    public static void main(String[] args) {
//        oopspackage.OOPS obj1 = new oopspackage.OOPS();
//        obj1.fun();
//    }
}
class taste extends OOPS{
    void tasty(){
        System.out.println("yummy");
    }
        }
class test extends Main {
    void drink(){
        System.out.println("Drinking");
    }
    public static void main(String [] args){
        test obj=new test();
        obj.fine();
        obj.drink();
    }
}