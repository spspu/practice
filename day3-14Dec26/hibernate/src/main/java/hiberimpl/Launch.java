package hiberimpl;

public class Launch {
    public static void main(String[] args) {
        Crud crud = new Crud();
        crud.getConnection();
//        crud.insertData();
        crud.readData();
//        crud.updateData(10);
//        crud.deleteData(10);
    }
}
