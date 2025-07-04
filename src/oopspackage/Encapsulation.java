package oopspackage;

public class Encapsulation {
    int age;
    String name;
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public void setName(String name){
        this.name=name;
    }
    public static void main(String [] args){
        Encapsulation ob=new Encapsulation();
        ob.setAge(90);
        ob.setName("ram");
        System.out.println(ob.getAge()+" "+ob.getName());
    }

}
