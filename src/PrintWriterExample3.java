import java.io.*;

public class PrintWriterExample3 {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter("ui.txt");
        BufferedReader br = new BufferedReader(new FileReader("abc.txt"));
        String line = br.readLine();
        while(line != null){
            pw.println(line);
            line = br.readLine();
        }
       br = new BufferedReader(new FileReader("dyx.txt"));
        line = br.readLine();
        while (line != null){
            pw.println(line);
            line = br.readLine();
        }
        pw.flush();
        pw.close();
    }
}
