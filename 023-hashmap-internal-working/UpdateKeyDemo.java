import java.util.HashMap;
import java.util.Map;

public class UpdateKeyDemo {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put(new String("Pen"), 10);
        System.out.println(map.put(new String("Pen"), 20));
        System.out.println(map.size());
        System.out.println(map.get("Pen"));
    }
}
