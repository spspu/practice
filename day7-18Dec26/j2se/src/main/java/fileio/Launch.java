package fileio;

import java.io.File;
import java.io.IOException;

public class Launch {
    public static void main(String[] args) throws IOException {
//        File file = new File("C:\\Users\\suraj\\Desktop\\Test\\abc.txt");
//        System.out.println("Folder Created Status: "+file.mkdir());
//        if (file!=null) {
//            System.out.println("File Created Status: "+file.createNewFile());
//        }else{
//            System.out.println("File Not Created Successfully");
//        }

        //file rename
//        System.out.println("Renamed Status: "+file.renameTo(new File("C:\\Users\\suraj\\Desktop\\Test\\raju.txt")));

        //create multiple file
//        for (int i = 0; i < 10; i++) {
//            File file = new File("C:\\Users\\suraj\\Desktop\\Test\\abc"+i+".txt");
//            System.out.println("File abc"+i+".txt Created Status "+file.createNewFile());
//        }

        //filter
//        File file = new File("C:\\Users\\suraj\\Desktop\\Test");
//        String[] list = file.list();
//        for (String s : list) {
//            if(s.startsWith("abc"))
//                System.out.println(s);
//        }

        //get file list
        File file = new File("C:\\Users\\suraj\\Desktop\\Test");
        File[] files = file.listFiles();
        for (File f : files) {
            System.out.println("File Deleted Status: "+f.delete());
        }

    }
}
