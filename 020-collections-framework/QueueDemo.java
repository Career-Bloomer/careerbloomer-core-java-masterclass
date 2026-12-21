import java.util.ArrayDeque;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<String> orders = new ArrayDeque<>();
        orders.offer("Order 1");
        orders.offer("Order 2");
        System.out.println(orders.peek());
        System.out.println(orders.poll());
        System.out.println(orders.peek());
    }
}
