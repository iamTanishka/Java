package collection;

import java.util.*;

//data is in constant but not in order
// in set we don't know the insertion order
// user ne input diya usi order order m store ho gya(input of data in same order)
// iteration is getting back the data for output
public class Setdemo {
    public static void main(String[] args) {
       //Fast lookup, no need for order, O(1) average time, unordered
        HashSet<Integer>list=new HashSet<Integer>(4);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(null);
        list.remove(7);
        System.out.println(list);
        Set<Integer>list2= new Set<Integer>() {
            @Override
            public int size() {
                return 0;
            }

            @Override
            public boolean isEmpty() {
                return false;
            }

            @Override
            public boolean contains(Object o) {
                return false;
            }

            @Override
            public Iterator<Integer> iterator() {
                return null;
            }

            @Override
            public Object[] toArray() {
                return new Object[0];
            }

            @Override
            public <T> T[] toArray(T[] a) {
                return null;
            }

            @Override
            public boolean add(Integer integer) {
                return false;
            }

            @Override
            public boolean remove(Object o) {
                return false;
            }

            @Override
            public boolean containsAll(Collection<?> c) {
                return false;
            }

            @Override
            public boolean addAll(Collection<? extends Integer> c) {
                return false;
            }

            @Override
            public boolean retainAll(Collection<?> c) {
                return false;
            }

            @Override
            public boolean removeAll(Collection<?> c) {
                return false;
            }

            @Override
            public void clear() {

            }

            @Override
            public boolean equals(Object o) {
                return false;
            }

            @Override
            public int hashCode() {
                return 0;
            }
        };
        //set as well as comparison functionality with the order is available in TreeSet.
        //	Need sorted (ascending) unique elements
        //O(log n) average time for operations
        TreeSet<Integer>list3=new TreeSet<>();
        list3.add(4);
        list3.add(99);
        list3.add(88);
        list3.add(5);
        list3.add(6);
        list3.add(7);
        list3.add(8);
        list3.add(9);
        list3.add(10);
      //  list3.add(null); does not take
       // list3.add(5); wont take duplicate
        System.out.println(list3);
        Iterator itr= list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }

    }
}
