import java.util.HashMap;
import java.util.Map;

public class ResizeDemo {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>(4, 0.75f);
        for (int i = 1; i <= 10; i++) {
            map.put(i, "Item" + i);
        }
        System.out.println(map.size());
        System.out.println(map.get(1));
        System.out.println(map.get(10));
    }
}
