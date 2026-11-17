package Projects.StudentProject;

import java.util.Scanner;

public class UseStudent{
    static void main() {
        Scanner sc = new Scanner(System.in);
        StudentService serv = new StudentService();
        int choice;
        int roll;
        String name;
        String Course;
        do{
            System.out.println();
            System.out.println("select an option");
            System.out.println("1.Add Student");
            System.out.println("2.Remove Student");
            System.out.println("3.view All Students");
            System.out.println("4.Search Student");
            System.out.println("5.Enroll Course");
            System.out.println("6.Drop Course");
            System.out.println("7.View Student Courses");
            System.out.println("8.Exit");

            System.out.println("Enter choice");
            choice = sc.nextInt();
            switch (choice){
                case 1->{
                    System.out.println("Enter roll ");
                    roll = sc.nextInt();
                    System.out.println("Enter name");
                    sc.nextLine();
                    name = sc.nextLine();
                    serv.addStudent(roll,name);
                }
                case 2->{
                    System.out.println("Enter roll to be removed");
                    roll = sc.nextInt();
                    serv.removeStudent(roll);
                }
                case 3->{
                    serv.viewAllStudent();
                }
                case 4->{
                    System.out.println("Enter roll no to be searched");
                    roll = sc.nextInt();
                    serv.searchStudentById(roll);
                }
                case 5->{
                    System.out.println("Enter roll for enrollment ");
                    roll = sc.nextInt();
                    System.out.println("Enter course name to be enrolled in");
                    sc.nextLine();
                    Course= sc.nextLine();
                    serv.enrollStudentInCourse(roll,Course);
                }
                case 6->{
                    System.out.println("Enter roll no for removing ");
                    roll = sc.nextInt();
                    System.out.println("Enter course name to be dropped");
                    sc.nextLine();
                    Course  = sc.nextLine();
                    serv.dropCourse(roll,Course);
                }
                case 7->{
                    System.out.println("Enter roll no for display courses");
                   roll = sc.nextInt();
                   serv.getCourses(roll);;
                }
                case 8->{
                    System.out.println("Thank you!");
                }
                default -> {
                    System.out.println("Wrong choice! try Again");
                }
            }

        }while (choice!=8);
    }
}
