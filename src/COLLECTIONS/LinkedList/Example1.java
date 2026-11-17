package COLLECTIONS.LinkedList;

import java.util.LinkedList;
import java.util.List;

public class Example1 {
    static void main() {
        List<String> myList = new LinkedList<>();
        myList.add("10");
        myList.add("20");
        myList.add("30");
        myList.add("30");
        myList.add(4,"99");
        System.out.println(myList);
  
    }
}
