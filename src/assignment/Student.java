package assignment;

public class Student {
    private Vehicle vehicle;
    public Student (Vehicle vehicle){
        this.vehicle = vehicle;
    }
    public void goToCollege(){
        vehicle.travel();
        System.out.println("reached college...");
    }
}
