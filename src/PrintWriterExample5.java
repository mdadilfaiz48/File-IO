import java.io.*;

public class PrintWriterExample5 {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter("output.txt");
        File f = new File("E:\\xtz");
        String[] s = f.list();
        for(String s1: s){
                File f1 = new File(f,s1);
            BufferedReader br = new BufferedReader(new FileReader(f1));
            String line = br.readLine();
            while(line != null){
                pw.println(line);
                line = br.readLine();

            }

        }
        pw.flush();
        pw.close();
    }
}
