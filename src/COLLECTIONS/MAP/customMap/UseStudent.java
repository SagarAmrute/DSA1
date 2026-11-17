package COLLECTIONS.MAP.customMap;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class UseStudent {
    static void main() {
        Map<Integer,Student> students = new TreeMap<>();
        Student s1 = new Student(102,55.7,"Raghav");
        Student s2 = new Student(103,75.7,"Satish");
        Student s3 = new Student(101,65.7,"Arpit");
        Student s4 = new Student(188,86.7,"Himanshu");

        students.put(s1.getRoll(),s1);
        students.put(s2.getRoll(),s2);
        students.put(s3.getRoll(),s3);
        students.put(s4.getRoll(),s4);
for(Map.Entry<Integer,Student>entryStudents: students.entrySet()){
    System.out.println("\tStudent"+entryStudents.getValue());
      }
    }
}
