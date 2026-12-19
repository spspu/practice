package fileio;

import java.io.File;
import java.nio.file.Path;

public class Launch {
    public static void main(String[] args) throws Exception{
        File file = new File("C:\\Users\\suraj\\Desktop\\test\\abc.txt");

        //file creation
//        boolean newFile = file.createNewFile();
//        if (newFile) {
//            System.out.println("file is created");
//        }else
//            System.out.println("file is not created");

        //create multiple file
//        for (int i = 0; i < 10; i++) {
//            File file1 = new File("C:\\Users\\suraj\\Desktop\\test\\abc"+i+".txt");
//            System.out.println("abc"+i+".txt created "+file1.createNewFile());
//        }

        //file rename
        boolean b = file.renameTo(new File("C:\\Users\\suraj\\Desktop\\test\\raju.txt"));
        System.out.println("file rename successfully "+b);

        //file deletion
//        System.out.println(file.delete());

        //file existence
//        System.out.println(file.exists());

        //get file path
//        System.out.println(file.getAbsolutePath());
//        System.out.println(file.getCanonicalPath());
//        relative path
//        System.out.println(System.getProperty("user.dir"));

        //get file name
//        System.out.println(file.getName());
        //get folder path
//        System.out.println(file.getParent());

        //directory check
//        System.out.println(file.isDirectory());

        //file size
//        System.out.println(file.length());

        //file list
//        for (String e : file.list()) {
//            if(e.startsWith("abc")) {System.out.println(e);}
//            if(e.contains("5")) {System.out.println(e);}
//            if(e.endsWith(".txt")) {System.out.println(e);}
//        }

        //give file list
//        for (File e  : file.listFiles()){
//            System.out.println("all files deleted successfully "+e.delete());
//        }

        //create multiple folder
//        for (int i = 0; i < 10; i++) {
//            File file2 = new File("C:\\Users\\suraj\\Desktop\\test"+i+"");
//            if (file2 != null) {
//                System.out.println("folder "+i+" created successfully "+file2.mkdir());
//            }
//        }

    }
}
