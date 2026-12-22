import java.util.Map;
import java.util.Optional;

public class OptionalPractice {
    public static void main(String[] args) throws Exception {
        Map<Integer, String> users = Map.of(1, "Ali");
        String known = find(users, 1).map(String::toUpperCase).orElse("UNKNOWN");
        String missing = find(users, 2).map(String::toUpperCase).orElse("UNKNOWN");
        System.out.println(known);
        System.out.println(missing);
    }
    static Optional<String> find(Map<Integer, String> users, int id) {
        return Optional.ofNullable(users.get(id));
    }
}
