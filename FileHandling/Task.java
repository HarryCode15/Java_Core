
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Task {

    public static void main(String[] args) {
        String message = "This is a test message for file handling.";
        try {
            FileOutputStream fos = new FileOutputStream("Task.txt", true);
            // write data
            byte[] data = message.getBytes();
            fos.write(data);
            fos.close();
            System.out.println("Data written successfully.");

            // read data
            FileInputStream fis = new FileInputStream("Task.txt");
            int readData;

            while ((readData = fis.read()) != -1) {
                System.out.print((char) readData);
            }

        } catch (Exception e) {
        }

    }
}
