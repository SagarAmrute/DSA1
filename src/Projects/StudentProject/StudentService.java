package Projects.StudentProject;

import java.util.*;

public class StudentService {
    private List<Student> stList;
    private Map<Integer, Student> stMap;

    public StudentService() {
        stMap = new HashMap<>();
        stList = new ArrayList<>();
    }

    public void addStudent(int roll, String name) {
        if (stMap.containsKey(roll)) {
            System.out.println("roll no " + roll + " already present");
            return;
        }
        Student s = new Student(roll, name);
        stMap.put(roll, s);
        stList.add(s);
        System.out.println("Student with roll: " + roll + " added successfully");
    }

    public void removeStudent(int roll) {

        Student s = stMap.get(roll);
        if (s == null) {
            System.out.println("roll no not found");
            return;
        }
        stMap.remove(roll);
        stList.remove(s);
        System.out.println("Student "+ roll+" is removed");
    }

    public void viewAllStudent() {
        if (stMap.isEmpty()) {
            System.out.println("no record not found");
            return;
        }
        for (Student s : stList) {
            System.out.println(s);
        }
    }

    public void searchStudentById(int roll) {
        Student s = stMap.get(roll);
        if (s == null) {
            System.out.println("student  not found");
            return;
        }
        System.out.println(s);

    }
    public void enrollStudentInCourse(int roll,String Course){
        Student s = stMap.get(roll);
        if (s == null) {
            System.out.println("student not found");
            return;
        }
        if(s.enrollCourse(Course)){
            System.out.println("student "+ roll + " successfully enrolled in course:"+ Course);
        }
        else {
            System.out.println("Student "+ roll+" already enrolled in course:" + Course);
        }
    }
    public void dropCourse(int roll,String Course){
        Student s = stMap.get(roll);
        if (s == null) {
            System.out.println("student not found");
            return;
        }
        if(s.removeCourse(Course)){
            System.out.println("Course "+ Course + " successfully removed");
        }
        else {
            System.out.println("Student " +roll+ " not enrolled in course:"+Course);
        }
    }
    public void getCourses(int roll){
        Student s = stMap.get(roll);
        if (s == null) {
            System.out.println("student not found");
            return;
        }
        Set<String> courseNames = s.getCourseName();
        if(courseNames.isEmpty()){
            System.out.println("Student " + roll+ " not enrolled in any course");
        }
        else {
            System.out.println("Student enrolled in ");
            System.out.println(courseNames);
        }
    }
}

