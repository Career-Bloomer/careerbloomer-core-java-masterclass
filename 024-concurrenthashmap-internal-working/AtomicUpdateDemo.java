import java.util.concurrent.ConcurrentHashMap;

public class AtomicUpdateDemo {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String, Integer> counts = new ConcurrentHashMap<>();
        Runnable update = () -> {
            for (int i = 0; i < 100; i++) counts.merge("count", 1, Integer::sum);
        };
        Thread a = new Thread(update);
        Thread b = new Thread(update);
        a.start(); b.start();
        a.join(); b.join();
        System.out.println(counts.get("count"));
    }
}
