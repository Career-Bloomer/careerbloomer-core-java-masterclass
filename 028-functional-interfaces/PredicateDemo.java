import java.util.function.Predicate;

public class PredicateDemo {
    public static void main(String[] args) throws Exception {
        Predicate<Integer> positive = n -> n > 0;
        Predicate<Integer> even = n -> n % 2 == 0;
        Predicate<Integer> valid = positive.and(even);
        System.out.println(valid.test(6));
        System.out.println(valid.test(-2));
    }
}
