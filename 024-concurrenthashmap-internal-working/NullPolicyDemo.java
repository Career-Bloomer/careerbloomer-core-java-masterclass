import java.util.concurrent.ConcurrentHashMap;

public class NullPolicyDemo {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        System.out.println(map.get("Missing"));
        try {
            map.put("Pen", null);
        } catch (NullPointerException e) {
            System.out.println("Null rejected");
        }
    }
}
