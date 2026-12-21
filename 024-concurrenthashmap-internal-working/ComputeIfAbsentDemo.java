import java.util.concurrent.ConcurrentHashMap;

public class ComputeIfAbsentDemo {
    public static void main(String[] args) {
        ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();
        System.out.println(cache.computeIfAbsent("A", k -> "Value A"));
        System.out.println(cache.computeIfAbsent("A", k -> "New value"));
        System.out.println(cache.size());
    }
}
