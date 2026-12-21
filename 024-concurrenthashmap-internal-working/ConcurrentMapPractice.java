import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentMapPractice {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String, Integer> counts = new ConcurrentHashMap<>();
        Thread a = new Thread(() -> {
            counts.merge("Pen", 1, Integer::sum);
            counts.merge("Book", 1, Integer::sum);
        });
        Thread b = new Thread(() -> counts.merge("Pen", 1, Integer::sum));
        a.start(); b.start();
        a.join(); b.join();
        System.out.println(counts.get("Pen"));
        System.out.println(counts.get("Book"));
    }
}
