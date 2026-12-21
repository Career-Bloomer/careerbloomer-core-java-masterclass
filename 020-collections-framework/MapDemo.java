import java.util.LinkedHashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        Map<String, Integer> prices = new LinkedHashMap<>();
        prices.put("Pen", 10);
        prices.put("Book", 20);
        prices.put("Pen", 12);
        System.out.println(prices.get("Pen"));
        System.out.println(prices.size());
        System.out.println(prices);
    }
}
