import java.util.function.Supplier;
import java.util.function.Consumer;

public class SupplierConsumer {
    public static void main(String[] args) throws Exception {
        Supplier<String> message = () -> "Ready";
        Consumer<String> print = System.out::println;
        String value = message.get();
        print.accept(value);
    }
}
