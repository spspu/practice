package fileio;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;

public class Launch4 {
    public static void main(String[] args) throws IOException {
//        String path="C:\\Users\\suraj\\Desktop\\Test\\abc.txt";
//        FileInputStream fis = new FileInputStream(path);
//        FileChannel inputChannel = fis.getChannel();
//        ByteBuffer byteBuffer = ByteBuffer.allocate(1024);
//        while (true) {
//            int read = inputChannel.read(byteBuffer);
//            if (read == -1) {
//                break;
//            }
//            byteBuffer.flip();
//            while (byteBuffer.hasRemaining()) {
//                byte b = byteBuffer.get();
//                System.out.println((char)b);
//            }
//            byteBuffer.clear();
//        }
//        inputChannel.close();
//        fis.close();


        String path="C:\\Users\\suraj\\Desktop\\Test\\abc.txt";
        FileOutputStream fos = new FileOutputStream(path);
        FileChannel outputChannel = fos.getChannel();
        ByteBuffer byteBuffer = ByteBuffer.allocate(1024);
        String data = "This is my country";
        byte[] bytes = data.getBytes();
        byteBuffer.put(bytes);
        byteBuffer.flip();
        while (byteBuffer.hasRemaining()) {
            outputChannel.write(byteBuffer);
        }
        byteBuffer.clear();
        outputChannel.close();
        fos.close();


    }
}
