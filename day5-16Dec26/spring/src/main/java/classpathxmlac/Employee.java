package classpathxmlac;

import java.util.List;

public class Employee {
//    private List<String> books;
    private List<Car> cars;
    public Employee(){

    }
    public Employee(List<Car> cars) {
        this.cars = cars;
    }

    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }
}
