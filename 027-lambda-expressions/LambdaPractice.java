import java.util.ArrayList;
import java.util.List;

public class LambdaPractice {
    public static void main(String[] args) throws Exception {
        List<String> names = new ArrayList<>(List.of("Pen", "Notebook", "Bag"));
        names.removeIf(name -> name.length() < 4);
        names.forEach(System.out::println);
    }
}
