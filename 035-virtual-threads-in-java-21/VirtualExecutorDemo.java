import java.util.concurrent.Executors;

public class VirtualExecutorDemo {
    public static void main(String[] args) throws Exception {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var a = executor.submit(() -> Thread.currentThread().isVirtual());
            var b = executor.submit(() -> Thread.currentThread().isVirtual());
            System.out.println(a.get());
            System.out.println(b.get());
        }
    }
}
