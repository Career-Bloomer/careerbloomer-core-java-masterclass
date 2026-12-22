import java.util.ArrayList;
import java.util.List;

public class DefensiveCopyDemo {
    public static void main(String[] args) throws Exception {
        List<String> source = new ArrayList<>(List.of("Pen"));
        Catalog catalog = new Catalog(source);
        source.add("Book");
        System.out.println(catalog.items());
        System.out.println(source);
    }
    record Catalog(List<String> items) {
        Catalog { items = List.copyOf(items); }
    }
}
