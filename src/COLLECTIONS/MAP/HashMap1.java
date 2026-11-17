package COLLECTIONS.MAP;

import java.util.*;

public class HashMap1 {
    static void main() {
        Map<Integer,String> myMap = new HashMap<>();
        myMap.put(204,"Rohit");
        myMap.put(215,"darshil");
        myMap.put(123,"ramya");
        //System.out.println(myMap.remove(215));

        Set<Integer>myValues = myMap.keySet();
        for(int x : myValues){
            System.out.println(x);
        }
        Collection<String>myName = myMap.values();
        for (String x : myName){
            System.out.println(x);
        }
      Set<Map.Entry<Integer,String>>both = myMap.entrySet();
        for(Map.Entry<Integer,String>x:both){
            System.out.println("the key is="+x.getKey()+" :And the value is ="+ x.getValue());
        }
    }
}

