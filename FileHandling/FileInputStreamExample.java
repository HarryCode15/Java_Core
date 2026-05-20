
import java.io.FileInputStream;
import java.io.IOException;



public class FileInputStreamExample{
    public static void main(String[] args) {
        try {
            FileInputStream file = new FileInputStream("Demo.txt");
            // FilterInputStream filter = new FilterInputStream(file) {};

            int data;
            while((data= file.read()) != -1){
                System.err.println((char) data);
            }
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}