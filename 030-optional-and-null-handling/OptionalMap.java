import java.util.Optional;

public class OptionalMap {
    public static void main(String[] args) throws Exception {
        Optional<String> item = Optional.of("Notebook");
        System.out.println(item.map(String::length).filter(n -> n > 5).orElse(0));
        System.out.println(item.filter(s -> s.length() < 4).orElse("Missing"));
    }
}
