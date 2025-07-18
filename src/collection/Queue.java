package collection;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

// thread safety concept in case of dead lock to save time, give each thread time for execution.
public class Queue {
    public static void main(String[] args) {
        Queue list=new Queue();
        PriorityQueue<Integer>list2=new PriorityQueue<>();
        list2.add(1);
        list2.add(2);
        list2.add(3);
        list2.add(4);
        list2.offer(55);
        list2.add(5);
        list2.add(6);
        list2.offer(7);
        list2.add(8);
        list2.offer(90);
        System.out.println(list2);
        System.out.println(list2.peek());
        System.out.println(list2.poll());//returns smallest element in the list
        System.out.println(list2.poll());
        System.out.println(list2.poll());
        System.out.println(list2);
        System.out.println(list2.poll());
        System.out.println(list2);
        System.out.println(list2.remove());
        System.out.println(list2);
        //array and stack featurs, faster then array, extra version of array stack linked list., null value not allow, not thread safe works according to order only,
        //interator is fast in time complexity, resizable
        ArrayDeque<Integer>list3=new ArrayDeque<>();
        list3.add(1);
        list3.add(2);
        list3.add(3);
        list3.add(4);
        list3.offer(55);
        list3.add(5);
        list3.add(6);
        list3.offer(7);
        list3.add(8);
        list3.offer(90);
        System.out.println(list3);
    }
}
