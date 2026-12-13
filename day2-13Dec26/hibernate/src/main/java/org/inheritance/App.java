package org.inheritance;

import org.inheritance.Crud;

public class App
{
    public static void main( String[] args )
    {
        Crud crud = new Crud();
        crud.getConnection();
        crud.dataInsert();
    }
}
