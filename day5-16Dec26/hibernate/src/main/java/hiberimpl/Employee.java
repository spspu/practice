package hiberimpl;

import jakarta.persistence.*;

@NamedNativeQueries({
        @NamedNativeQuery(
                name = "insert",
                query = "INSERT INTO employee (name,city) VALUE (:name,:city)",
                resultClass = Employee.class)
})
@NamedQueries({
        @NamedQuery(
                name = "read",
                query = "FROM Employee"
        ),
        @NamedQuery(
                name = "update",
                query = "UPDATE Employee SET name=:name, city=:city WHERE id=:id"
        ),
        @NamedQuery(
                name="delete",
                query = "DELETE FROM Employee WHERE id=:id"
        )
})
//@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String city;

    public Employee(int id, String name, String city) {
        this.id = id;
        this.name = name;
        this.city = city;
    }

    public Employee() {

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
