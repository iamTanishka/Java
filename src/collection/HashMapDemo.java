package collection;

import java.util.*;

//TreeMap- try
public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer,String> list=new HashMap<>();
        list.put(12,"hi");
        list.put(2,"hello");
        list.put(17,"wow");
        list.put(4,"nice");
        list.put(15,"yey");
        list.put(6,"ho");
        list.put(7,null);
        list.put(8,"wow");
        list.put(9,"nice");
        list.put(10,"yey");
        list.put(11,"ho");
        System.out.println(list);
//iteration and insertion order is not maintained
        TreeMap<Integer,String> list2=new TreeMap<>();
        list2.put(1,"hi");
        list2.put(2,"hello");
        list2.put(3,"wow");
        list2.put(5,"nice");
        list2.put(6,"yey");
        list2.put(6,"ho");
        list2.put(4,null);
        list2.put(3,"hum");
        //re assigning the value at 3
        System.out.println(list2);
        //only sorter data will print
        //Map does not borrow anything of collection
        //Map is the part of collection so cant use iterator
        //Interator does not support key value so it has its own entry set
        Set s=list.entrySet();  //Changing of data into set(to borror)(object of set is created here)
        Iterator itr= s.iterator();
        while(itr.hasNext()){
            //System.out.println(itr.next()); // itr is like a cursure that check if hasnext then return
            Map.Entry m=(Map.Entry)itr.next();
            System.out.println(m.getKey()+" "+m.getValue());
        }
        //Own iterator of map is for each loop
        for(Map.Entry<Integer,String> mapentry : list.entrySet()){
            System.out.println(mapentry.getKey()+" "+mapentry.getValue());
        }
        list.forEach((Key, Value)->{
            System.out.println(Key+" "+Value);
        });
    }
}
