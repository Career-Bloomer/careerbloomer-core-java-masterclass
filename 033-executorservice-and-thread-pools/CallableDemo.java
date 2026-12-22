import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public class CallableDemo {
    public static void main(String[] args) throws Exception {
        Callable<String> load = () -> "Loaded";
        try (var pool = Executors.newSingleThreadExecutor()) {
            var result = pool.submit(load);
            System.out.println(result.get());
            System.out.println(result.isDone());
        }
    }
}
