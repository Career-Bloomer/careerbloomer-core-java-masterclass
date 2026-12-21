import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class ComparatorContractDemo {
    public static void main(String[] args) {
        Comparator<String> order = Comparator.comparingInt(String::length)
                .thenComparing(Comparator.naturalOrder());
        Set<String> words = new TreeSet<>(order);
        words.add("Dog"); words.add("Cat"); words.add("A");
        System.out.println(words);
    }
}
