import java.util.List;

public class StreamPractice {
    public static void main(String[] args) throws Exception {
        List<Order> orders = List.of(new Order("A", 30), new Order("B", 80),
            new Order("C", 50));
        List<String> ids = orders.stream().filter(o -> o.total() >= 50)
            .map(Order::id).sorted().toList();
        System.out.println(ids);
    }
    record Order(String id, int total) {}
}
