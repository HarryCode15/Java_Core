
import java.io.File;
import java.io.IOException;


class CreateFileWithPath{
    public static void main(String[] args) {
        try {
            File file = new File("C:\\Users\\harsh\\Documents\\My docs\\Lang note\\JAVA\\Java_Core\\FileHandling\\FileClass\\demo.txt");

            if(file.createNewFile()){
                System.out.println("File Created : "+file.getAbsolutePath());
            }else{
                System.out.println("File Already Exists.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}