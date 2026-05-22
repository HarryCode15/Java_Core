
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;



class ReadLineExample{
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("Demo.txt"));
            String line;
            while((line = br.readLine()) !=null){
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}