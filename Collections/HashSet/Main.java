
import java.util.HashSet;
import java.util.Iterator;

public class Main{
    public static void main(String[] args) {
        HashSet<String> name = new HashSet<>();
        
        name.add("Harry");
        name.add("Harry");
        name.add("Neha");
        name.add("Amit");
        name.add("Raju");

        System.out.println(name);

        Iterator it = name.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        System.out.println("HashCode of the clonned set : "+name.hashCode());
    }
}