package COLLECTIONS.ArrayList;

public class Emp implements Comparable<Emp>{
     int age;
     String name;
    double sal;

    public Emp(int age, String name, double sal) {
        this.age = age;
        this.name = name;
        this.sal = sal;

    }

//    public String toString() {
//        return "name:" + this.name ;
//    }
//
//}

//    public String toString() {
//
//        return "age:" + age + ",name:" + name + ",sal:" + sal;
//    }

    public int compareTo(Emp o) {
        return this.age - o.age;
    }
}

