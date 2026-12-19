package fileio;

import java.io.*;
import java.nio.file.Path;

public class Launch1 {
    public static void main(String[] args) throws IOException {
//        String path="C:\\Users\\suraj\\Desktop\\test\\raju.txt";
//        FileReader fileReader = new FileReader(path);
////        FileInputStream fileReader = new FileInputStream(path);
//        while (fileReader != null) {
//            int read = fileReader.read();
//            if (read == -1) {
//                break;
//            }
//            System.out.println((char)read);
//        }


        //writer
//        String path="C:\\Users\\suraj\\Desktop\\test\\raju.txt";
//        FileWriter fileWriter = new FileWriter(path);
//        fileWriter.write("hello");
//        fileWriter.close();

        String source="C:\\Users\\suraj\\Desktop\\test\\beliver.jpg";
        FileInputStream fileInputStream = new FileInputStream(source);
        String destination="C:\\Users\\suraj\\Desktop\\test1\\beliver.jpg";
        FileOutputStream fileOutputStream = new FileOutputStream(destination);
        byte[] bytes = new byte[fileInputStream.available()];
        int index=0;
        while (true) {
            int read = fileInputStream.read();
            if (read == -1) {
                break;
            }
            bytes[index]=(byte)read;
            index++;
        }
        fileOutputStream.write(bytes);
        fileOutputStream.close();
        fileInputStream.close();




    }
}
