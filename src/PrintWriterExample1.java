import java.io.*;

public class PrintWriterExample1 {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter("abc.txt");
        BufferedReader br = new BufferedReader(new FileReader("dyx.txt"));

        String line = br.readLine();


        while(line != null){
            pw.println(line);
            line = br.readLine();
        }
        br = new BufferedReader(new FileReader("ui.txt"));
        line = br.readLine();
        while(line != null){
            pw.println(line);
            line = br.readLine();
        }
        pw.flush();
        pw.close();
    }
}
