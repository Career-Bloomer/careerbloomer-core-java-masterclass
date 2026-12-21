import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetPractice {
    public static void main(String[] args) {
        List<String> input = List.of("Pen", "Book", "Pen", "Bag");
        Set<String> unique = new HashSet<>(input);
        Set<String> ordered = new LinkedHashSet<>(input);
        Set<String> sorted = new TreeSet<>(input);
        System.out.println(unique.size());
        System.out.println(ordered);
        System.out.println(sorted);
    }
}
