package collection;

import java.util.ArrayList;
import java.util.Iterator;
public class ListDemo {
    public static void main(String [] args){
        ArrayList<Object> list=new ArrayList<>();
        list.add(55);
        list.add(36);
        list.add(898);
        list.add(36);
        list.add("tany");
        list.add(88);
        list.add(null);
//        list.addAll(2,list2);
        System.out.println(list.size());
        System.out.println(list.get(3));
//        for (int i:list){
//            System.out.println(i);
//        }
        //traverse using for each loop
//        for (Object i:list){
//            System.out.println(i);
//        }
        //taversal using for loop
//        for(int i=0; i<list.size(); i++){
//            System.out.println(list.get(i));
//        }
        Iterator itr= list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        System.out.println(list);
        list.remove(4);
        //help with data manipulation as well
        list.set(2,"tany");
        System.out.println(list);
        //linear(sequential) data structure, time consuming-bcz memory address isnot known, memory location not continuous,
        //insert,delete,update using arraylist and linked list
    }
}
