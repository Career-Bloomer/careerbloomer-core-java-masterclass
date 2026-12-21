import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class IndexedAccess {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>(List.of(10, 20, 30, 40));
        List<Integer> b = new LinkedList<>(a);
        System.out.println(a.get(2));
        System.out.println(b.get(2));
    }
}
