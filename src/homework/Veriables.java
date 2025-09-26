package homework;

//three types- local,instance,static
public class Veriables {
    int age=10;
    void run(){
        System.out.println(num);
    }
    //cant be dublicated
    static int num=98;
    public static void main(String[] args) {
        Veriables ob=new Veriables();
        ob.run();
        System.out.println(ob.age);
        ob.age=56;
        System.out.println(ob.age);
        float num=90;
        System.out.println(num);
    }

}
