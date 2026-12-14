package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App
{
    public static void main( String[] args )
    {
        Crud crud = new Crud();
        crud.getConnection();
//        crud.dataInsert("rahul","patna");
//        crud.dataRead(1);
//        crud.dataUpdate(1,"chandu","kolkata");
//        crud.dataDelete(1);
    }
}
