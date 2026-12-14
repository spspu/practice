package hiberimpl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import java.util.List;

public class Crud {
    Configuration configuration;
    SessionFactory factory;
    Session session;
    public void getConnection(){
        configuration = new Configuration();
        configuration.configure();
        factory = configuration.buildSessionFactory();
        session = factory.openSession();
//        System.out.println(session);
    }
    //insert
    public void insertData(){
        session.getTransaction().begin();
        Employee employee = new Employee(10, "rahul", "pune");
        session.save(employee);
        session.getTransaction().commit();
        System.out.println("data insertion successfully");
    }
    //read
    public void readData(){
        String hql="FROM Employee";
        Query<Employee> namedQuery = session.createQuery(hql,Employee.class);
        List<Employee> resultList = namedQuery.getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getId()+"-"+e.getName()+"-"+e.getCity());
        }
        System.out.println("data read successfully");
    }
    //update
    public void updateData(int id){
        Employee employee = session.find(Employee.class, id);
        if (employee != null) {
            String sql="UPDATE employee SET name = :name, city=:city WHERE id=:id";
            session.getTransaction().begin();
            NativeQuery nativeQuery = session.createNativeQuery(sql);
            nativeQuery.setParameter("name", "khusbu");
            nativeQuery.setParameter("city","paryagraj");
            nativeQuery.setParameter("id", id);
            int i = nativeQuery.executeUpdate();
            session.getTransaction().commit();
            System.out.println(i+" - data updated successfully");
        }else
            throw new IdNotFondException("id doesn't exist");
    }
    //delete
    public void deleteData(int id){
        Employee employee = session.find(Employee.class, id);
        if (employee != null) {
            String sql="DELETE FROM employee WHERE id=:id";
            session.getTransaction().begin();
            NativeQuery nativeQuery = session.createNativeQuery(sql);
            nativeQuery.setParameter("id", id);
            int i = nativeQuery.executeUpdate();
            session.getTransaction().commit();
            System.out.println(i+" - data deleted successfully");
        }else
            throw new IdNotFondException("id doesn't exist");
    }
}
