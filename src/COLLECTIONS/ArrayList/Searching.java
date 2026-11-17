package COLLECTIONS.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class Searching {
    static void main() {
        List<String> mylist = new ArrayList<>(List.of("sagar", "sachin", "himanshu", "riyan"));
        mylist.add(1, "rama");
        System.out.println(mylist);
        String str = mylist.get(0);
        System.out.println(str.charAt(0));

        mylist.remove(1);
        mylist.remove("sagar");
        mylist.remove(0);
        System.out.println(mylist);
    }
}
