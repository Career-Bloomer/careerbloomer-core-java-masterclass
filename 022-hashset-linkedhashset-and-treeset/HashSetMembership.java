import java.util.HashSet;
import java.util.Set;

public class HashSetMembership {
    public static void main(String[] args) {
        Set<String> items = new HashSet<>();
        items.add("Pen"); items.add("Book");
        System.out.println(items.add("Pen"));
        System.out.println(items.size());
        System.out.println(items.contains("Book"));
    }
}
