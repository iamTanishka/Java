package oopspackage;
//by extending thread class
public class ThreadDemo extends Thread {
    @Override
    public void run(){
        System.out.println("thread running");
    }
    public static void main(String[] args) {
        ThreadDemo ob=new ThreadDemo();
        ob.start();
        System.out.println("outside");
        ob.run();
        ThreadDemo ob2=new ThreadDemo();
        ob2.start();
        System.out.println("hello");
    }
}