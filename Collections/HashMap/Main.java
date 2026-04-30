
import java.util.HashMap;

public class Main{
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Harry");
        map.put(2, "Ram");
        map.put(2, "Varun");
        map.put(3, "Karan");

        System.out.println(map);
        System.out.println(map.get(2));
        System.out.println(map.remove(1));
        System.out.println(map);
        System.out.println(map.containsKey(2));
        System.out.println(map.containsKey(1));
    }
}