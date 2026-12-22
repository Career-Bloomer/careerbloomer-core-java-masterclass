import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class VirtualTaskPractice {
    public static void main(String[] args) throws Exception {
        Semaphore permits = new Semaphore(1);
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var a = executor.submit(() -> work(permits, 20));
            var b = executor.submit(() -> work(permits, 30));
            System.out.println(a.get() + b.get());
        }
    }
    static int work(Semaphore permits, int amount) throws InterruptedException {
        permits.acquire();
        try { return amount; }
        finally { permits.release(); }
    }
}
