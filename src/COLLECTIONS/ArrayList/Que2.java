package COLLECTIONS.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class Que2 {
    static void main() {
        List<Integer> mylist = new ArrayList<>(List.of(2,3,6,3,3,4,3));
        for(int x : mylist){
            if(mylist.contains(x)){
                System.out.println(x);
            }
        }

    }
}
