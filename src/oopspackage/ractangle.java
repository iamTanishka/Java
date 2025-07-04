package oopspackage;

abstract class heloo{
    abstract void area(int a,int b);
}

class circle extends heloo{
    @Override
    void area(int a,int b){
        System.out.println(22/7*a*a);
    }
}
public class ractangle extends heloo {
    @Override
    void area(int a, int b) {
        System.out.println(a * b);
    }
    public static void main(String[] args) {
        ractangle ob2 = new ractangle();
        circle ob = new circle();
        ob2.area(5,6);
        ob.area(1,0);
    }
}