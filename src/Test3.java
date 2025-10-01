import java.io.File;
import java.io.IOException;

public class Test3 {
    public static void main(String[] args) throws IOException {
        File f = new File("adil123");
        System.out.println(f.exists());
        f.mkdir();
        System.out.println(f.exists());
        File f1 = new File("adil123","xyz.txt");
        f1.createNewFile();
        System.out.println(f.exists());
        File f2 = new File(f,"ui.txt");
        f2.createNewFile();
        System.out.println(f2.exists());
    }
}
