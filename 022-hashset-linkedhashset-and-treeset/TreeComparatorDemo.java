import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class TreeComparatorDemo {
    public static void main(String[] args) {
        Comparator<String> byLength = Comparator.comparingInt(String::length);
        Set<String> words = new TreeSet<>(byLength);
        words.add("Cat");
        System.out.println(words.add("Dog"));
        System.out.println(words);
    }
}
