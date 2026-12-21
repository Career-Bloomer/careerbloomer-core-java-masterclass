import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class IteratorTraversal {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>(List.of(10, 20, 30));
        List<Integer> b = new LinkedList<>(a);
        int sum = 0;
        for (int value : b) sum += value;
        System.out.println(sum);
        System.out.println(a.equals(b));
    }
}
