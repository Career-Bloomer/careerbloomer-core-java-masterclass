import java.util.concurrent.ConcurrentHashMap;

public class ConditionalRemoveDemo {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.put("Pen", 10);
        System.out.println(map.replace("Pen", 10, 20));
        System.out.println(map.remove("Pen", 10));
        System.out.println(map.remove("Pen", 20));
        System.out.println(map.containsKey("Pen"));
    }
}
