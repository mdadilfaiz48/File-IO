import java.io.File;
import java.io.IOException;

public class Test2 {
    public static void main(String[] args) throws IOException {
//        File f = new File("adil789");
//        System.out.println(f.exists());
//        f.mkdir();
//        System.out.println(f.exists());

//        File f1 = new File("student456");
//        f1.mkdir();
//        System.out.println(f1.exists());

        File f2 = new File("student456","student.txt");
        f2.createNewFile();
        System.out.println(f2.exists());
    }
}
