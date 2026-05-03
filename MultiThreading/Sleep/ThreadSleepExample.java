public class ThreadSleepExample{
    public static void main(String[] args) {
        try {
            System.out.println("Program Started.");
            Thread.sleep(5000);
            System.out.println("Program Resumed after 5 Second.");
            
        } catch (InterruptedException e) {
        }
    }
}