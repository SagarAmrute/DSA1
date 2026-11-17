package COLLECTIONS.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class MonthName {
    public static void months (){
        List<String> monthList = new ArrayList<>(List.of("jan","feb","march","apr"));
        int i = monthList.size()-1;

        while (i >= 0){
             System.out.println(monthList.get(i));
            i--;
        }
    }
    static void main() {
        months();
    }
}
