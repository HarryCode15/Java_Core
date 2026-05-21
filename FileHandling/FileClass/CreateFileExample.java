
import java.io.File;
import java.io.IOException;



class CreateFileExample{
    public static void main(String[] args) {
        try {
            File file = new File("sample.txt");

            if(file.createNewFile()){
                System.out.println("File created successfully : "+file.getName());
            }else{
                System.out.println("File arlready exists.");
            }
        } catch (IOException e) {
            System.err.println("An error occured while creating the file");
            e.printStackTrace();
        }
    }
}