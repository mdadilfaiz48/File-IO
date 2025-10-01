import java.io.File;
import java.io.IOException;

public class Test1 {
    public static void main(String[] args) throws IOException {
        File f = new File("delete.txt");
        System.out.println(f.exists());
        f.createNewFile();
        System.out.println(f.exists());

         }
}
