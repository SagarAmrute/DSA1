package COLLECTIONS.TreeSet;

import java.util.Set;
import java.util.TreeSet;

public class UseCustom {
    static void main() {
        Set<CustomTreeSet> mySet = new TreeSet<>();

        CustomTreeSet s1 = new  CustomTreeSet(7000,"linordo","java ki atmkatha 1");
        CustomTreeSet s2 = new  CustomTreeSet(300,"linordo 2","java ki atmkatha 2");
        CustomTreeSet s3 = new  CustomTreeSet(500,"gosling","java ki atmkatha 3 ");
        CustomTreeSet s4 = new  CustomTreeSet(6000,"gems gosling","java ki atmkatha 4 ");
        mySet.add(s1);
        mySet.add(s2);
        mySet.add(s3);
        mySet.add(s4);

for(CustomTreeSet x : mySet)
        System.out.println(x);
    }
}