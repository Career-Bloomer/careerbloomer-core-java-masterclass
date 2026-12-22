import java.util.concurrent.Executors;
import java.util.List;
import java.util.concurrent.Callable;

public class PoolPractice {
    public static void main(String[] args) throws Exception {
        List<Callable<Integer>> tasks = List.of(() -> 4, () -> 6, () -> 8);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var results = pool.invokeAll(tasks);
            int sum = 0;
            for (var result : results) sum += result.get();
            System.out.println(sum);
        }
    }
}
