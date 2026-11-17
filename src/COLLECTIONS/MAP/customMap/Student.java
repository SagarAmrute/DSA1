package COLLECTIONS.MAP.customMap;

public class Student {
    private int roll;
    private double per;
    private String name;

    public Student(int roll,double per,String name){
        this.name = name;
        this.per = per;
        this.roll= roll;
    }
    public int getRoll(){
        return roll;
    }

    @Override
    public String toString() {
        return " roll="+this.roll+ " name="+this.name+ " percentage=" + this.per;
    }
}
