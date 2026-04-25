
public class Main {

    public static void main(String[] args) {
        try {
            int[] arr = {10, 20, 30};
            System.out.println(arr[2]);

            try {
                int a = 10;
                int b = 0;
                System.out.println(a / b);
            } catch (ArithmeticException e) {
                System.out.println("Inner Catch: Cannot Divide by Zero.");
            } catch (Exception e) {
                System.out.println("An Error occured!!");
            }
            System.out.println("Program Continues...");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer Catch: Array Index Out of Bound.");
        }
    }
}
