package xmlbeanfactory;

public class Employee {
    private int age;
    private float money;
    private String city;

    public Employee(){

    }

    public Employee(int age, float money, String city) {
        this.age = age;
        this.money = money;
        this.city = city;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public float getMoney() {
        return money;
    }

    public void setMoney(float money) {
        this.money = money;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
