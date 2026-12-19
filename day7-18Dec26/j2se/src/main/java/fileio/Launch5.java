package fileio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Iterator;
import java.util.List;

public class Launch5 {
    public static void main(String[] args) throws IOException {
        String src="C:\\Users\\suraj\\Desktop\\Test\\alone.jpg";
        Path path = Paths.get(src);
//        System.out.println(path.getRoot());
//        System.out.println(path.getParent());

//        Iterator<Path> iterator = path.iterator();
//        while (iterator.hasNext()){
//            System.out.println(iterator.next());
//        }

        String dest="C:\\Users\\suraj\\Desktop\\Test2\\beliver.jpg";

//        System.out.println("Files Copied: "+Files.copy(Paths.get(src),Paths.get(dest)));

//        System.out.println("File Created: "+Files.createFile(Paths.get(dest)));
//        System.out.println("Directory Created: "+Files.createDirectories(Paths.get(dest)));

//        System.out.println("Read: "+Files.readString(Paths.get(src)));
//        System.out.println("Write: "+Files.write(Paths.get(src), "Hello".getBytes()));

//        List<String> strings = Files.readAllLines(Paths.get(src));
//        for (String s : strings)
//            System.out.println("Read: "+s);

        byte[] bytes = Files.readAllBytes(Paths.get(src));
        System.out.println("Move with byte: "+Files.write(Paths.get(dest),bytes));






    }
}
