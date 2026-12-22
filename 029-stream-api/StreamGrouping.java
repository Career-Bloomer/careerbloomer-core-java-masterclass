import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class StreamGrouping {
    public static void main(String[] args) throws Exception {
        List<String> names = List.of("Pen", "Book", "Bag", "Pen");
        Map<String, Long> counts = names.stream().collect(
            Collectors.groupingBy(n -> n, TreeMap::new, Collectors.counting()));
        System.out.println(counts);
    }
}
