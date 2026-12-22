import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FixedPoolDemo {
    public static void main(String[] args) throws Exception {
        try (var pool = Executors.newFixedThreadPool(2)) {
            Future<Integer> a = pool.submit(() -> 20 + 5);
            Future<Integer> b = pool.submit(() -> 10 * 3);
            System.out.println(a.get());
            System.out.println(b.get());
        }
    }
}
