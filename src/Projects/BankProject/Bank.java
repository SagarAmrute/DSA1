package Projects.BankProject;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Bank {
    private String EmpName;
   private Set<Long> id;

    public Bank(String empName) {
       this.EmpName =  empName;
       this.id = new HashSet<>();

    }
}
