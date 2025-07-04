package oopspackage;

public class inheritance {
    int fine() {
        System.out.println("hi");
        return 0;
    }
}
class just extends inheritance {
    void join() {
        System.out.println("hello");
    }
}
class C extends inheritance {
    public static void main(String [] args){
        C ob=new C();
        ob.fine();
    }
}