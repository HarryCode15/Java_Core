public class Main{
    static String name;
    static String dept;
    
    Main(String name){
        this.name = name;
    }

    static void printName(){
        System.out.println("Name: "+name+", Department: "+dept);
    }

    public static void main(String[] args) {
        Main.name = "Rajesh";
        Main.dept = "computer Science";
        Main.printName();
    }
}