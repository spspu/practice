package jpaimpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Crud {

    public void getConnection(){
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("config");
        EntityManager manager = factory.createEntityManager();
        System.out.println(manager);
    }
}
