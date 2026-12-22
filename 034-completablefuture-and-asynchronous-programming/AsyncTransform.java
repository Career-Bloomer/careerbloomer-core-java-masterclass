import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class AsyncTransform {
    public static void main(String[] args) throws Exception {
        try (var pool = Executors.newFixedThreadPool(2)) {
            var future = CompletableFuture.supplyAsync(() -> 20, pool)
                .thenApply(n -> n * 3);
            System.out.println(future.join());
        }
    }
}
