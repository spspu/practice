package org.inheritance;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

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
    public void dataInsert(){
        session.getTransaction().begin();
        Cricketer cricketer = new Cricketer(10, "dhoni", 178, "wk");
        Footballer footballer = new Footballer(11, "ronaldo", 4, "gk");
        session.persist(cricketer);
        session.persist(footballer);
        session.getTransaction().commit();
        System.out.println(" - data successfully inserted");
    }

}
