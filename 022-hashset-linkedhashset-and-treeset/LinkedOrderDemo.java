import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedOrderDemo {
    public static void main(String[] args) {
        Set<String> items = new LinkedHashSet<>();
        items.add("Pen"); items.add("Book"); items.add("Pen");
        System.out.println(items);
    }
}
