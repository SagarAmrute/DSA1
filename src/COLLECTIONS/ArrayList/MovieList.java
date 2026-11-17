package COLLECTIONS.ArrayList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MovieList {
    private static void mList() {
        List<String> movieList = new ArrayList<>(List.of("pathaan", "dangal", "bahubali", "pushpa"));
        // new ArrayList<>(List.of() ----->[this is mutable]  [and that is not]

        Scanner sc = new Scanner(System.in);
        System.out.println("enter movie name");
        String userMovie = sc.next().toLowerCase();
        int index = movieList.indexOf(userMovie);
        if (index != -1) {
            System.out.println("movie rank is:" + (index + 1));
        } else {
            System.out.println(userMovie + ":is not ranked in top 4 movies");
        }
    }

    static void main() {
        mList();
    }
}
