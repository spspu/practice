package fileio;

import java.io.*;

public class Launch2 {
    public static void main(String[] args) throws IOException {
//        String path="C:\\Users\\suraj\\Desktop\\Test\\abc.txt";
//        BufferedReader bufferedReader = new BufferedReader(new FileReader(path));
////        BufferedInputStream bufferedReader = new BufferedInputStream(new FileInputStream(path));
//        while (true) {
//            int read = bufferedReader.read();
//            if (read == -1) {
//                break;
//            }
//            System.out.println((char)read);
//        }


//        String path="C:\\Users\\suraj\\Desktop\\Test\\abc.txt";
//        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(path));
//        bufferedWriter.write("where are u going today");
//        bufferedWriter.close();
        
        
        String source="C:\\Users\\suraj\\Desktop\\Test\\alone.jpg";
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(source));
        String destination="C:\\Users\\suraj\\Desktop\\Test1\\alone.jpg";
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(destination));
        byte[] bytes = new byte[bufferedInputStream.available()];
        int index=0;
        while (true) {
            int read = bufferedInputStream.read();
            if (read == -1) {
                break;
            }
            bytes [index] = (byte) read;
            index++;
        }
        bufferedOutputStream.write(bytes);

    }
}
