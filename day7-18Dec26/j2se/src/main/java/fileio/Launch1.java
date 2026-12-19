package fileio;

import java.io.*;

public class Launch1 implements AutoCloseable{
    public static void main(String[] args) throws IOException {
//        String path="C:\\Users\\suraj\\Desktop\\Test\\abc.txt";
//        FileReader fileReader = new FileReader(path);
////        FileInputStream fileReader = new FileInputStream(path);
//        while (true) {
//            if (fileReader.read()==-1) {
//                break;
//            }
//            System.out.println((char)fileReader.read());
//        }


//        String path="C:\\Users\\suraj\\Desktop\\Test\\abc.txt";
//        try(FileWriter fileWriter = new FileWriter(path);){
//            fileWriter.write("this is my country");
//        }


        String source="C:\\Users\\suraj\\Desktop\\test\\alone.jpg";
        String destination="C:\\Users\\suraj\\Desktop\\test1\\beliver.jpg";
        try(FileInputStream fis = new FileInputStream(source); FileOutputStream fos = new FileOutputStream(destination);){
            byte[] bytes = new byte[fis.available()];
            int index=0;
            while (true) {
                int read = fis.read();
                if (read == -1) {
                    break;
                }
                bytes [index] = (byte) read;
                index++;
            }
            fos.write(bytes);
        }
        

    }

    @Override
    public void close() throws Exception {

    }
}
