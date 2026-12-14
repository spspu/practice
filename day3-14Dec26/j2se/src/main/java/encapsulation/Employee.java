package encapsulation;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Employee {

    private int id;
    private String name;
    private String city;

    public Employee(int id, String name, String city) {
        this.id = id;
        this.name = name;
        this.city = city;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
    public List display(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a pin: ");
        int pin=scanner.nextInt();
        if (pin==1111) {
            List<? extends Serializable> list = Arrays.asList(getId(), getName(), getCity());
            return list;
        }else
            throw new InvalidPinException("Pin Not Found");
    }
}
