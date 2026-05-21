
import java.io.FileInputStream;
import java.io.SequenceInputStream;

class SequenceInputStreamExample {

    public static void main(String[] args) {
        try {
            FileInputStream file1 = new FileInputStream("Demo.txt");
            FileInputStream file2 = new FileInputStream("Output.txt");
            FileInputStream file3 = new FileInputStream("Task.txt");

            SequenceInputStream sis = new SequenceInputStream(file1, file2);
            SequenceInputStream sis2 = new SequenceInputStream(sis, file3);

            int i;
            while((i = sis2.read()) != -1){
                System.out.print((char) i);
            }

            sis2.close();
            file1.close();
            file2.close();
            file3.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
