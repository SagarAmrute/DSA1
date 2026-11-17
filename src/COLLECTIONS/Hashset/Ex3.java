package COLLECTIONS.Hashset;

import java.util.HashSet;
import java.util.Set;

public class Ex3 {
    static void main() {
        Set<String> names = new HashSet<>();
        String s1 = new String("amit");
        names.add(s1);
        String s2 = new String("sumit");
        names.add(s2);
        String s3 = new String("amit");
        names.add(s3);

        System.out.println("total elements :" + names.size());

        for (String str : names){
            System.out.println(str);
        }
        System.out.println("data:" + s1 + "hashcode:"+ s1.hashCode());
        System.out.println("data:" + s2 + "hashcode:"+ s2.hashCode());
        System.out.println("data:" + s3 + "hashcode:"+ s3.hashCode());

    }
}
