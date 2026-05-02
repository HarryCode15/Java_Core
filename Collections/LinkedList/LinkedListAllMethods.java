
import java.util.Collections;
import java.util.LinkedList;

public class LinkedListAllMethods{
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        //add
        list.add("Java");
        list.add("C#");
        list.add("Python");

        // addFirst / addLast
        list.addFirst("Start");
        list.addLast("End");
        System.out.println("List: "+list);

        // get
        System.out.println("get(2): "+list.get(2));
        System.out.println("First: "+list.getFirst());
        System.out.println("Last: "+list.getLast());

        // set
        list.set(2, "DotNet");

        // remove
        list.remove();
        list.removeFirst();
        list.removeLast();
        list.remove();

        //  contains
        System.out.println(list.contains("Java"));

        // size
        System.out.println("Size: "+list.size());

        // addAll
        LinkedList<String> list2 = new LinkedList<>();
        list2.add("Go");
        list2.add("Rush");
        list.addAll(list2);

        // removeAll
        list.removeAll(list2);

        // retainAll
        list.add("Java");
        list.retainAll(Collections.singleton("Java"));

        // queue methods
        list.offer("New");
        System.out.println("Peek: "+list.peek());
        System.out.println("Poll: "+list.poll());

        // clear
        list.clear();
    }
}