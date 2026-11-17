package COLLECTIONS.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class useEmp {
    static void main() {
        List<Emp> empList = new ArrayList<>();
//        Emp e1 = new Emp(21, "sumit", 24000.0);
//        Emp e2 = new Emp(25, "rohit", 39000.0);
//        Emp e3 = new Emp(22, "riya", 19000.0);

        empList.add(new Emp(21, "sumit", 24000.0));
        empList.add(new Emp(25, "rohit", 39000.0));
//        empList.add(e2);
//        empList.add(e3);

Collections.sort(empList);
        System.out.println("before sorting");
        for(Emp x : empList){
            System.out.println(x.name +" "+x.age+" "+ x.sal);
        }
        //we are going to sort this list
        //Collections.sort(empList);   //yaha ye puch raha hai konsa object sort karu aur kis basis par sort karu

    }
}
