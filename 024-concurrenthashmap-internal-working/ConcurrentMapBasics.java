import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentMapBasics {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.put("Pen", 10);
        System.out.println(map.putIfAbsent("Pen", 20));
        System.out.println(map.get("Pen"));
        System.out.println(map.putIfAbsent("Book", 30));
    }
}
