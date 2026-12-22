import java.util.ArrayList;
import java.util.List;

public class LambdaSort {
    public static void main(String[] args) throws Exception {
        List<String> names = new ArrayList<>(List.of("Bob", "Anita", "Al"));
        names.sort((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println(names);
    }
}
