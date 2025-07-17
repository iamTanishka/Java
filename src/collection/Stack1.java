package collection;

import java.util.Stack;

public class Stack1 {
    public static void main(String[] args) {
        Stack<Integer>list=new Stack<>();
        list.push(1);
        list.push(2);
        list.push(3);
        list.push(5);
        list.push(6);
        list.push(7);
        list.push(8);
        list.push(9);
        list.push(10);
        list.remove(7);
        list.pop();
        System.out.println(list);
        System.out.println(list.search(3));
        System.out.println(list.contains(3));
    }
}
