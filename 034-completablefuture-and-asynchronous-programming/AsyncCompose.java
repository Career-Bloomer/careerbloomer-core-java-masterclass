import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class AsyncCompose {
    public static void main(String[] args) throws Exception {
        try (var pool = Executors.newFixedThreadPool(2)) {
            var result = CompletableFuture.supplyAsync(() -> "A", pool)
                .thenCompose(id -> CompletableFuture.supplyAsync(() -> id + "-details", pool));
            System.out.println(result.join());
        }
    }
}
