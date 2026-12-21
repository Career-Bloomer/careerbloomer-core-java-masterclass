import java.util.LinkedHashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {
        Set<String> names = new LinkedHashSet<>();
        names.add("Pen");
        names.add("Book");
        System.out.println(names.add("Pen"));
        System.out.println(names);
    }
}
