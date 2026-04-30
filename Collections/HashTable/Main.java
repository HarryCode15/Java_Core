
import java.util.Hashtable;

public class Main{
    public static void main(String[] args) {
        Hashtable<Integer, String> table = new Hashtable<>();

        table.put(1, "Harry");
        table.put(2, "Ram");
        table.put(2, "Varun");
        table.put(3, "Karan");

        System.out.println(table);
        
        System.out.println(table.get(2));
        System.out.println(table.remove(1));
        System.out.println(table);
        System.out.println(table.containsKey(2));
        System.out.println(table.containsKey(1));
    }
}