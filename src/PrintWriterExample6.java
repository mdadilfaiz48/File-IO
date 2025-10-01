import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class PrintWriterExample6 {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter("dyx.txt");
        BufferedReader br = new BufferedReader(new FileReader("abc.txt"));
        String line = br.readLine();
        while(line != null){
            boolean available = false;
            BufferedReader br1 = new BufferedReader((new FileReader("delete.txt")));
            String target = br1.readLine();
            while(target != null){
                if(line.equals(target)){
                    available = true;
                    break;
                }
                target = br.readLine();
            }
            if(available == false){
                pw.println(line);
            }
            line = br1.readLine();
        }
    }
}
