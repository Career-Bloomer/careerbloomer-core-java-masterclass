import java.util.HashMap;
import java.util.Map;

public class KeyContractDemo {
    public static void main(String[] args) throws Exception {
        Map<ProductKey, Integer> stock = new HashMap<>();
        stock.put(new ProductKey("A"), 5);
        System.out.println(stock.get(new ProductKey("A")));
        System.out.println(stock.containsKey(new ProductKey("B")));
    }
    record ProductKey(String id) {}
}
