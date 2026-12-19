package classpathxmlac;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Launch {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext ac =
                new ClassPathXmlApplicationContext("beans.xml");
        Employee emp = ac.getBean("emp", Employee.class);

        for (Car c : emp.getCars()) {
            System.out.println(c.getClass()+" \t "+c.getPrice()+"-"+c.getColor());
        }
        System.out.println(emp.getCars().getClass());
    }

}
