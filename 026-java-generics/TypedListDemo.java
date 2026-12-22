import java.util.ArrayList;
import java.util.List;

public class TypedListDemo {
    public static void main(String[] args) throws Exception {
        List<String> names = new ArrayList<>();
        names.add("Ali");
        names.add("Java");
        String first = names.get(0);
        System.out.println(first);
        System.out.println(names.size());
    }
}
