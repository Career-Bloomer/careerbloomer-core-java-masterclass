import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ReverseOrderDemo {
    public static void main(String[] args) {
        List<Integer> values = new ArrayList<>(List.of(30, 10, 20));
        values.sort(Comparator.reverseOrder());
        System.out.println(values);
    }
}
