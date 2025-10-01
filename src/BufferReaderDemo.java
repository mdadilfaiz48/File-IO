import java.io.*;

public class BufferReaderDemo {
    public static void main(String[] args) throws IOException {
        int count = 0;
        FileReader fr = new FileReader("abc.txt");
        BufferedReader br = new BufferedReader(fr);
        String line = br.readLine();
        while(line != null){
            count++;
            System.out.println(line);
            line = br.readLine();
        }
        br.close();
    }
}
