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

    public void getConnection() {
        configuration = new Configuration();
        configuration.configure();
        factory = configuration.buildSessionFactory();
        session = factory.openSession();
//        System.out.println(session);
    }

    public void insertData() {
        session.getTransaction().begin();
        String sql = "INSERT INTO employee (name,city) VALUES('rahul','pune'),('prakash','hydrabad')";
        NativeQuery nativeQuery = session.createNativeQuery(sql);
        int i = nativeQuery.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i + " - data inserted successfully");
    }

    public void readData() {
        String hql = "FROM Employee";
        Query<Employee> query = session.createQuery(hql, Employee.class);
        List<Employee> resultList = query.getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getId() + "-" + e.getName() + "-" + e.getCity());
        }
        System.out.println("data read successfully");
    }

    public void updateData() {
        String hql = "UPDATE Employee SET name=:name, city=:city WHERE id=:id";
        session.getTransaction().begin();
        Query query = session.createQuery(hql);
        query.setParameter("id", 2);
        query.setParameter("name", "dipik");
        query.setParameter("city", "chnnai");
        int i = query.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i + " - data updated successfully");
    }
    public void deleteData(){
        String hql="DELETE FROM Employee WHERE id=:id";
        session.getTransaction().begin();
        Query query = session.createQuery(hql);
        query.setParameter("id", 2);
        int i = query.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i+" - data deleted successfully");
    }
}