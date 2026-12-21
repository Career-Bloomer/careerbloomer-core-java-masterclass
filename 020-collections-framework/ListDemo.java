import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Pen");
        names.add("Book");
        names.add("Pen");
        System.out.println(names);
        System.out.println(names.get(1));
    }
}
