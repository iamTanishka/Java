package collection;

import java.util.Vector;
//can create copy also,capacity find, clear list, contains-element and contains all-sublist,
// copy all add two lists, fist element,for each loop, index find,
// remove if-at particular condition, retainAll-delete at all except some element,
public class VectorDemo {
    public static void main(String[] args) {
        Vector<Integer> list=new Vector<>(4);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(null);
        list.add(1,55);
        list.remove(6);
        System.out.println(list);
        System.out.println(list.capacity());
        System.out.println(list.isEmpty());
        System.out.println(list);
        list.remove(3);
        list.clear();
        System.out.println(list);
    }
}
