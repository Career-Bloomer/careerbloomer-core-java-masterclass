import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapPractice {
    public static void main(String[] args) {
        Map<String, Integer> counts = new HashMap<>();
        for (String item : List.of("Pen", "Book", "Pen")) {
            counts.put(item, counts.getOrDefault(item, 0) + 1);
        }
        System.out.println(counts.get("Pen"));
        System.out.println(counts.get("Book"));
        System.out.println(counts.containsKey("Bag"));
    }
}
