import java.util.List;

public class StreamReduction {
    public static void main(String[] args) throws Exception {
        List<Integer> prices = List.of(10, 20, 30);
        int sum = prices.stream().reduce(0, Integer::sum);
        long count = prices.stream().filter(n -> n >= 20).count();
        System.out.println(sum);
        System.out.println(count);
    }
}
