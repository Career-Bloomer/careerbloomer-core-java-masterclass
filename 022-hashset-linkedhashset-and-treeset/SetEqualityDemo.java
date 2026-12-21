import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SetEqualityDemo {
    public static void main(String[] args) {
        Set<Integer> a = new HashSet<>(List.of(1, 2, 3));
        Set<Integer> b = new LinkedHashSet<>(List.of(3, 2, 1));
        System.out.println(a.equals(b));
        System.out.println(b.contains(4));
    }
}
