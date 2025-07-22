package oopspackage;

public class RunnableThread implements Runnable {
    @Override
    public void run(){
        System.out.println("Inside main threadd");
    }
    public static void main(String[] args) {
        Thread ob=new Thread(){
        @Override
        public void run(){
            System.out.println("Thread 1");
            System.out.println("Thread 1");
            System.out.println("Thread 1");
            System.out.println("Thread 1");
            System.out.println("Thread 1");
            System.out.println("Thread 1");
        }
        };
        ob.start();
        Thread ob2=new Thread() {
            @Override
            public void run() {
                System.out.println("Thread 2");
            }
        };
        ob2.start();
    }
}
