package org.manytomany;

public class App
{
    public static void main( String[] args )
    {
        Crud crud = new Crud();
        crud.getConnection();
//        crud.dataInsert();
        crud.dataReadEmp();
    }
}
