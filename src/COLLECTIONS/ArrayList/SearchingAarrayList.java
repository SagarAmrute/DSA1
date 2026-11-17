package COLLECTIONS.ArrayList;

import java.util.List;
import java.util.Scanner;

public class SearchingAarrayList {
    static void main() {
        Scanner sc = new Scanner(System.in);
        List<String> li = List.of("pathaan", "gadar 2", "the kerala story", "rarkpl");
        System.out.println("Enter movie name ");
        String mn = sc.nextLine().toLowerCase();
        int pos = li.indexOf(mn);
        if (pos == -1) {
            System.out.println(mn + ":is not found in list");
        } else {
            System.out.println(mn + "rank is--->" + pos + 1);
        }
    }
}
