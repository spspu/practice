package hiberimpl;

public class Launch {
    public static void main(String[] args) {
        Crud1 crud = new Crud1();
        crud.getConnection();
//        crud.insertData();
        crud.readData();
//        crud.updateData();
//        crud.deleteData();
    }
}
