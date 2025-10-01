import java.io.*;

public class PrintWriterExample2 {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter("abc.txt");
        BufferedReader br1 = new BufferedReader(new FileReader("dyx.txt"));
        String line1 = br1.readLine();
        BufferedReader br2 = new BufferedReader(new FileReader("ui.txt"));
        String line2 = br2.readLine();

        while (line1 != null || line2 != null){
            if(line1 != null){
                pw.println(line1);
                line1 = br1.readLine();
            }
            if(line2 != null){
                pw.println(line2);
                line2 = br2.readLine();
            }
        }
        pw.flush();
        pw.close();

    }
}
