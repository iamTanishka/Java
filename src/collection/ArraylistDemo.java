package collection;
import java.util.ArrayList;
public class ArraylistDemo {
    public static void main(String[] args) {
        long start=System.nanoTime();
        ArrayList<Integer>list=new ArrayList<>();
        list.add(55);
        list.add(36);
        list.add(898);
        list.set(2,88);
        list.remove(1);
        System.out.println(list);
        long end=System.nanoTime();
        System.out.println((end -start)/1000000);

    }
}
