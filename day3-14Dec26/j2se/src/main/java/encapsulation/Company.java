package encapsulation;

import java.io.Serializable;

public class Company {
    public void display(Employee employee) {
//        System.out.println(employee.getId()+"-"+employee.getName()+"-"+employee.getCity());
        for (Object e : employee.display()) {
            System.out.println(e);
        }
    }
}
