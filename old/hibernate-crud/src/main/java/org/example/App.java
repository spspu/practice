package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App{
    public static void main(String[] args) {

        EntityManagerFactory factory = Persistence.createEntityManagerFactory("config");
        EntityManager manager = factory.createEntityManager();
        System.out.println(manager);

        Crud crud = new Crud();
//        crud.insertData("rahul","chennai");
//        crud.updateData(5,"ajay","pabhera");
//        crud.deleteData(2);
        crud.readData(1);
    }

}
