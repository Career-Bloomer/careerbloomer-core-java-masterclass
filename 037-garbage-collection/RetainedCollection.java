import java.util.ArrayList;
import java.util.List;

public class RetainedCollection {
    public static void main(String[] args) throws Exception {
        List<byte[]> cache = new ArrayList<>();
        cache.add(new byte[16]);
        cache.add(new byte[32]);
        System.out.println(cache.size());
        cache.clear();
        System.out.println(cache.size());
    }
}
