package jpaimpl;

import jakarta.persistence.*;

import java.util.List;

public class Crud {
    EntityManagerFactory factory;
    EntityManager manager;
    public void getConnection(){
        factory = Persistence.createEntityManagerFactory("config");
        manager = factory.createEntityManager();
//        System.out.println(manager);
    }
    public void insertData(){
        manager.getTransaction().begin();
        String sql="INSERT INTO employee (name,city) VALUES ('dilip','chandigarh'),('alok','hisar')";
        Query nativeQuery = manager.createNativeQuery(sql);
        int i = nativeQuery.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data inserted successfully");
    }
    public void readData(){
        String jpql="SELECT e FROM Employee e";
        TypedQuery<Employee> query = manager.createQuery(jpql, Employee.class);
        List<Employee> resultList = query.getResultList();
        for (Employee e : resultList) {
            System.out.println(e.getId()+"-"+e.getName()+"-"+e.getCity());
        }
        System.out.println("data read successfully");
    }
    public void updateData(){
        String jpql="UPDATE Employee e SET e.name=:name, e.city=:city WHERE e.id=:id";
        manager.getTransaction().begin();
        Query query = manager.createQuery(jpql);
        query.setParameter("id", 2);
        query.setParameter("name", "rohan");
        query.setParameter("city", "jaipur");
        int i = query.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data updated successfully");
    }
    public void deleteData(){
        String jpql="DELETE FROM Employee e WHERE e.id=:id";
        manager.getTransaction().begin();
        Query query = manager.createQuery(jpql);
        query.setParameter("id", 2);
        int i = query.executeUpdate();
        manager.getTransaction().commit();
        System.out.println(i+" - data deleted successfully");
    }

}
