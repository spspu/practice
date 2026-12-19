package fileio;

import java.io.*;

public class Launch3 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //Serialization
//        Employee employee = new Employee(10,"gopi");
//        String path="C:\\Users\\suraj\\Desktop\\Test\\obj.txt";
//        FileOutputStream fos = new FileOutputStream(path);
//        ObjectOutputStream oos = new ObjectOutputStream(fos);
//        oos.writeObject(employee);
//        oos.close();
//        fos.close();

        //Deserialization
        String path="C:\\Users\\suraj\\Desktop\\Test\\obj.txt";
        FileInputStream fis = new FileInputStream(path);
        ObjectInputStream ois = new ObjectInputStream(fis);
        Employee employee = (Employee) ois.readObject();
        System.out.println(employee);

    }
}
