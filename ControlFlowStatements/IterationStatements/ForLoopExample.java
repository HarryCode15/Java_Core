
public class ForLoopExample {

    public static void main(String[] args) {

        // Basic for loop
        for (int i = 1; i <= 10; i++) {
            System.err.println("Number is " + i);
        }

        // Enhanced for loop
        int[] num = {10, 20, 30, 40};
        // dataType iterator : nameOfArray
        for (int n : num) {
            System.out.println("Number in array is " + n);
        }
    }
}
