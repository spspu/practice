package fileio;

import java.io.Serializable;

public class Employee implements Serializable {
    private static final long serialVersionUID=1L;
    private int id;
    private String city1;
    public Employee(int id, String city) {
        this.id = id;
        this.city1 = city;
    }
    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", city='" + city1 + '\'' + '}';
    }
}


