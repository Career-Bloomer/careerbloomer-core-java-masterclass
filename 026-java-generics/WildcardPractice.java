import java.util.ArrayList;
import java.util.List;

public class WildcardPractice {
    public static void main(String[] args) throws Exception {
        List<Integer> source = List.of(2, 4);
        List<Number> target = new ArrayList<>();
        copy(source, target);
        System.out.println(target);
        System.out.println(total(source));
    }
    static void copy(List<? extends Number> source,
                     List<? super Number> target) {
        target.addAll(source);
    }
    static double total(List<? extends Number> values) {
        double sum = 0;
        for (Number n : values) sum += n.doubleValue();
        return sum;
    }
}
