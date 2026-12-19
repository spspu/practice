package xmlbeanfactory;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

public class Launch {
    public static void main(String[] args) {
        BeanFactory factory = new XmlBeanFactory(new ClassPathResource("beans.xml"));

        Employee emp = factory.getBean("emp",Employee.class);

        System.out.println(emp.getAge()+"-"+emp.getMoney()+"-"+emp.getCity());
    }
}