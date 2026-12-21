import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsPractice {
    public static void main(String[] args) {
        List<String> orders = List.of("Pen", "Book", "Pen");
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String product : orders) {
            counts.put(product, counts.getOrDefault(product, 0) + 1);
        }
        Set<String> unique = new LinkedHashSet<>(orders);
        System.out.println(orders);
        System.out.println(unique);
        System.out.println(counts);
    }
}
