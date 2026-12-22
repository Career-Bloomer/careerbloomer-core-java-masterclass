import java.util.Map;
import java.util.Optional;

public class OptionalLookup {
    public static void main(String[] args) throws Exception {
        Map<String, String> names = Map.of("A", "Pen");
        System.out.println(Optional.ofNullable(names.get("A")).orElse("Unknown"));
        System.out.println(Optional.ofNullable(names.get("B")).orElse("Unknown"));
    }
}
