package org.example;

public class App{
    public static void main(String[] args) {
        Crud crud = new Crud();
        crud.getConnection();
//        crud.dataInsert("rahul","bombay");
//        crud.dataRead(5);
//        crud.dataUpdate(4,"prakash","bhojpur");
        crud.dataDelete(4);
    }
}
