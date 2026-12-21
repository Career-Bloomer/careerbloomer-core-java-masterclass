import java.util.ArrayList;
import java.util.List;

public class ArrayListInsert {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>(List.of("A", "C", "D"));
        tasks.add(1, "B");
        System.out.println(tasks);
        tasks.remove(2);
        System.out.println(tasks);
    }
}
