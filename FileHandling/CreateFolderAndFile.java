
import java.io.File;
import java.io.IOException;




class CreateFolderAndFile{
    public static void main(String[] args) {
        try{
            File folder = new File("C:\\Users\\harsh\\Documents\\My docs\\Lang note\\JAVA\\Java_Core\\FileHandling\\FileClass");
            if(folder.exists()){
                folder.mkdir();
            }

            File file = new File(folder, "employee.txt");
            if(file.createNewFile()){
                System.out.println("File created successfully : "+file.getAbsolutePath());
            }else{
                System.out.println("File already Exists.");
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}