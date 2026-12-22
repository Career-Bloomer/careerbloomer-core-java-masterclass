import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class AsyncRecover {
    public static void main(String[] args) throws Exception {
        try (var pool = Executors.newSingleThreadExecutor()) {
            var result = CompletableFuture.<Integer>supplyAsync(() -> {
                throw new IllegalStateException("Unavailable");
            }, pool).exceptionally(error -> -1);
            System.out.println(result.join());
        }
    }
}
