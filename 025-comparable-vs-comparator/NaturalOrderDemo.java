import java.util.ArrayList;
import java.util.List;

public class NaturalOrderDemo {
    public static void main(String[] args) {
        List<Integer> values = new ArrayList<>(List.of(30, 10, 20));
        values.sort(null);
        System.out.println(values);
    }
}
