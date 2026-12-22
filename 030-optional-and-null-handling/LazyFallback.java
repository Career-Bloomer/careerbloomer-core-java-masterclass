import java.util.Optional;

public class LazyFallback {
    public static void main(String[] args) throws Exception {
        Optional<String> value = Optional.of("Ready");
        System.out.println(value.orElse(fallback()));
        System.out.println(value.orElseGet(LazyFallback::fallback));
    }
    static String fallback() {
        System.out.println("Fallback called");
        return "Default";
    }
}
