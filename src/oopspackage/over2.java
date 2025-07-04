package oopspackage;

class vehicle{
    void bike(){
        System.out.println("2 wheels");
    }
}
public class over2 extends vehicle{
    @Override
    void bike(){
        System.out.println("blue");
    }
    public static void main(String [] args){
        vehicle ob=new vehicle();
        over2 ob2=new over2();
        ob.bike();
        ob2.bike();
    }
}