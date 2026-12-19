package deepcopy;

public class Launch {
    static void main(String[] args) {
        Address address = new Address("pune");
        Employee employee = new Employee(10,address);
        Employee employee1 = new Employee(employee.getId(),new Address(employee.getAddress().getCity()));

        employee1.getAddress().setCity("hydrabad");
        
        System.out.println(employee);
        System.out.println(employee1);
    }
}
