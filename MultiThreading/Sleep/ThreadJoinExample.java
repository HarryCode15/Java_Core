
public class ThreadJoinExample {

    public static void main(String[] args) {
        Task t1 = new Task();
        Thread th1 = new Thread(t1, "1st Thread");
        Task t2 = new Task();
        try {
            th1.start();
            th1.join();
            t2.start();
            t2.join();
            System.out.println("Main completed");
        } catch (InterruptedException e) {
        }
    }
}

class Task extends Thread {

    public void run() {
        System.out.println(Thread.currentThread().getName() + " started");
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
        }
        System.out.println(Thread.currentThread().getName() + " finished");
    }
}
