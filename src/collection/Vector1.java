package collection;

import java.util.Vector;

public class Vector1 {
    public static void main(String[] args) {
        Vector<Integer>list=new Vector<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);
        list.remove(7);
        System.out.println(list);
        System.out.println(list.contains(8));
    }
}
