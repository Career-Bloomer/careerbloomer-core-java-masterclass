import java.util.HashMap;
import java.util.Map;

public class CollisionDemo {
    public static void main(String[] args) {
        String a = "FB", b = "Ea";
        Map<String, Integer> map = new HashMap<>();
        map.put(a, 10); map.put(b, 20);
        System.out.println(a.hashCode() == b.hashCode());
        System.out.println(a.equals(b));
        System.out.println(map.get(a));
        System.out.println(map.get(b));
    }
}
