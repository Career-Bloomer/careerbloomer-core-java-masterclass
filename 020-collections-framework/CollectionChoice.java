import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class CollectionChoice {
    static void showSize(Collection<String> items) {
        System.out.println(items.size());
    }

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Set<String> set = new LinkedHashSet<>();
        for (String item : new String[] {"A", "B", "A"}) {
            list.add(item);
            set.add(item);
        }
        showSize(list);
        showSize(set);
    }
}
