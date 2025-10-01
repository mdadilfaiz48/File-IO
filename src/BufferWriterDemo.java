import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferWriterDemo {

    public static void main(String[] args) throws IOException {
        FileWriter fw = new FileWriter("abc.txt");
        BufferedWriter bw = new BufferedWriter(fw);

        bw.write(97);
        bw.write("dil");
        bw.newLine();
        char[] ch = {'a','b','c'};
        bw.write(ch);
        bw.newLine();
       bw.write("tajpur");
        bw.flush();
        bw.close();

    }
}
