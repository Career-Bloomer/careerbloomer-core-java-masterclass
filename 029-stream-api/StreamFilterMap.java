import java.util.List;

public class StreamFilterMap {
    public static void main(String[] args) throws Exception {
        List<Integer> values = List.of(1, 2, 3, 4, 5);
        List<Integer> result = values.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * n)
            .toList();
        System.out.println(result);
    }
}
