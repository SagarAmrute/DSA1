package COLLECTIONS.Hashset;

import java.util.Objects;

public class Person {
    private String name;

    public Person(String name ){
        this.name = name;
    }

    public String toString(){
        return name;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
    public boolean equals (Object o){
        Person q = (Person) o;
        if(this.name.equals(q.name)){
            return true;
        }
        else {
            return false;
        }
    }

}
