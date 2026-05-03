
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadpoolExample{
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 10; i++) {
            executor.execute(new Task());            
        }
        executor.shutdown();
    }
}

class Task implements Runnable{
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName()+" executing task");
    }
}