package collection;

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        long start=System.nanoTime();
        LinkedList<Integer> list =new LinkedList<Integer>();
        list.addFirst(90);
        list.add(8);
        list.add(33);
        list.set(0,12);
        list.remove(2);
        System.out.println(list);
        long end=System.nanoTime();
        System.out.println((end-start)/1_000_000);
        //stack,vector
    }
}