public class DestructorExample{
    public static void main(String[] args) {
        // FileHandling file = new FileHandling();
        Demo demo = new Demo();

        demo = null;
        System.gc();
    }
}

// class FileHandling{
//     public FileHandling() {
//         System.out.println("File Handling Constructor");
//     }
//     // ~FileHandling() {
//     //     System.out.println("File Handling Constructor");
//     // }
// }

class Demo{

    public Demo() {
        System.out.println("Constructro called!");
    }

    @Override
    protected void finalize() throws Throwable{
        System.out.println("Finalize method is called!");
    }    
}