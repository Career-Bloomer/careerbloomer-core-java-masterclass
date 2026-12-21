import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListBasics {
    public static void main(String[] args) {
        List<String> a = new ArrayList<>();
        List<String> b = new LinkedList<>();
        a.add("Pen");
        a.add("Book");
        a.add("Pen");
        b.addAll(a);
        System.out.println(a);
        System.out.println(b);
    }
}
