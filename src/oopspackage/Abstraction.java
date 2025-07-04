package oopspackage;

public abstract class Abstraction {
    void run(){
        System.out.println(" running");
    }

    abstract void eat();
    public static void main(String [] args){
     Abstraction ob= new Abstraction() {
         @Override
         void eat() {
             System.out.println("eating");
         }
     };
     ob.run();
     ob.eat();
    }
}




