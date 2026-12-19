package jpaimpl;

import jakarta.persistence.*;

import java.util.List;

public class Crud1 {
    EntityManagerFactory factory;
    EntityManager manager;
    public void getConnection(){
        factory = Persistence.createEntityManagerFactory("config");
        manager = factory.createEntityManager();
//        System.out.println(manager);
    }
    public void insertData(){
        manager.getTransaction().begin();
        String sql="insert";
        Query namedQuery = manager.createNamedQuery(sql);
        int i = namedQuery.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data inserted successfully");
    }
    public void readData(){
        String jpql="read";
        TypedQuery<Employee> namedQuery = manager.createNamedQuery(jpql, Employee.class);
        List<Employee> resultList = namedQuery.getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getId()+"-"+e.getName()+"-"+e.getCity());
        }
        System.out.println("data read successfully");
    }
    public void updateData(){
        String jpql="update";
        manager.getTransaction().begin();
        Query namedQuery = manager.createNamedQuery(jpql);
        namedQuery.setParameter("id", 2);
        namedQuery.setParameter("name", "rohan");
        namedQuery.setParameter("city", "jaipur");
        int i = namedQuery.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data updated successfully");
    }
    public void deleteData(){
        String jpql="delete";
        manager.getTransaction().begin();
        Query namedQuery = manager.createNamedQuery(jpql);
        namedQuery.setParameter("id", 2);
        int i = namedQuery.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data deleted successfully");
    }

}
