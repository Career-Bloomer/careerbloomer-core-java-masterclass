import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class AsyncCombinePractice {
    public static void main(String[] args) throws Exception {
        try (var pool = Executors.newFixedThreadPool(2)) {
            var price = CompletableFuture.supplyAsync(() -> 120, pool);
            var shipping = CompletableFuture.supplyAsync(() -> 15, pool);
            var total = price.thenCombine(shipping, Integer::sum);
            System.out.println(total.join());
        }
    }
}
