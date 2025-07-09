package collection;
//Lifo based linear data structure,pop,peek,add,isEmpty()-Returns true if the stack is empty.search(Object o)-Returns position from top (1-based).
import javax.security.auth.Subject;
import java.util.Stack;

public class stackDemo {
    public static void main(String[] args) {
        Stack<Integer> list=new Stack<>();
        Stack<Integer> list1=new Stack<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.push(5);
        list.push(6);
        list.push(7);
        System.out.println(list);
        list.set(2,5);
        System.out.println(list.peek());
        list.pop();
        list.pop();
        System.out.println(list);
        int position = list.search(2);
        System.out.println("position of 2 from top"+position);
        System.out.println(list);
        list1.push(10);
        list1.push(20);
        list1.push(30);
        list.addAll(list1);
        System.out.println(list);
    }
}
