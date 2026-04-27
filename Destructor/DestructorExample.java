public class DestructorExample{
    public static void main(String[] args) {
        FileHandling file = new FileHandling();
    }
}

class FileHandling{
    public FileHandling() {
        System.out.println("File Handling Constructor");
    }
    // ~FileHandling() {
    //     System.out.println("File Handling Constructor");
    // }
}