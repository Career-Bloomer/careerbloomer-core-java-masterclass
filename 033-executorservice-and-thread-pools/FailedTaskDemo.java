import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

public class FailedTaskDemo {
    public static void main(String[] args) throws Exception {
        try (var pool = Executors.newSingleThreadExecutor()) {
            var task = pool.submit(() -> { throw new IllegalStateException("Invalid"); });
            try { task.get(); }
            catch (ExecutionException e) {
                System.out.println(e.getCause().getMessage());
            }
        }
    }
}
