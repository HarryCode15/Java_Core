public class MultithreadingRunnableInterfaceExample{
    public static void main(String[] args) {
        // Create runnable task object
        MyTask task = new MyTask();

        // create thread object and pass runnable task object
        Thread t1 = new Thread(task, "1st Thread");
        t1.start();
        System.out.println(t1.getName());
    }
}

class MyTask implements Runnable{
    public void run(){
        System.out.println("Threa using runnable...");
    }
}