import java.lang.ref.WeakReference;
import java.lang.ref.Reference;

public class WeakReferenceDemo {
    public static void main(String[] args) throws Exception {
        Object item = new Object();
        WeakReference<Object> weak = new WeakReference<>(item);
        System.out.println(weak.get() == item);
        Reference.reachabilityFence(item);
    }
}
