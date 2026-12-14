package encapsulation;

public class Launch {
    static void main(String[] args) {
        Employee employee = new Employee(10, "rahul", "pune");
        Company company = new Company();
        company.display(employee);
    }
}
