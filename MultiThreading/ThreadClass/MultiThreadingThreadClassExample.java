
public class MultiThreadingThreadClassExample {

    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start(); // starts new thread

        Thread t2 = new Thread("2nd Thread");
        t2.start();
        System.out.println(t2.getName());

        // Naming thread and current thread
        MyThread t3 = new MyThread();
        t3.setName("3rd Thread");
        t3.start();

    }
}

class MyThread extends Thread {

    public void run() {
        System.out.println(Thread.currentThread().getName());
        System.out.println("Thread is running...");
    }

    public void sysCheck() {
        System.out.println(Thread.currentThread().getName());
        System.out.println("All current thread systems are up...");
    }
}
