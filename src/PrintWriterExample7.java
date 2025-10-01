import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class PrintWriterExample7 {
    public static void main(String[] args) throws IOException {
        BufferedReader br1 = new BufferedReader(new FileReader("abc.txt"));
        PrintWriter pw = new PrintWriter("ui.txt");
        String line1 = br1.readLine();
        while(line1 != null){
            boolean available = false;
            BufferedReader br2 = new BufferedReader(new FileReader("ui.txt"));
            String target = br2.readLine();
            while(target != null){
                if(line1.equals(target)){
                    available = true;
                    break;
                }
                target = br2.readLine();
            }
            if(available == false){
                pw.println(line1);
                pw.flush();
            }
            line1 = br1.readLine();
        }

    }
}
