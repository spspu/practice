package hiberimpl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import java.util.List;

public class Crud1 {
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
        String query = "insert";
        Query namedQuery = session.createNamedQuery(query);
        namedQuery.setParameter("name", "suresh");
        namedQuery.setParameter("city", "chandigarh");
        int i = namedQuery.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i+" - data inserted successfully");
    }

    public void readData() {
        String hql = "read";
        Query namedQuery = session.createNamedQuery(hql);
        List<Employee> resultList = namedQuery.getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getId() + "-" + e.getName() + "-" + e.getCity());
        }
        System.out.println("data read successfully");
    }

    public void updateData() {
        String hql = "update";
        session.getTransaction().begin();
        Query namedQuery = session.createNamedQuery(hql);
        namedQuery.setParameter("id", 3);
        namedQuery.setParameter("name", "dipik");
        namedQuery.setParameter("city", "chennai");
        int i = namedQuery.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i + " - data updated successfully");
    }
    public void deleteData(){
        String hql="delete";
        session.getTransaction().begin();
        Query namedQuery = session.createNamedQuery(hql);
        namedQuery.setParameter("id", 3);
        int i = namedQuery.executeUpdate();
        session.getTransaction().commit();
        System.out.println(i+" - data deleted successfully");
    }
}