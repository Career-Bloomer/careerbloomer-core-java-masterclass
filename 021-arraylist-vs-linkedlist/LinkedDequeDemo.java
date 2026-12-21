import java.util.Deque;
import java.util.LinkedList;

public class LinkedDequeDemo {
    public static void main(String[] args) {
        Deque<String> tasks = new LinkedList<>();
        tasks.addLast("Normal");
        tasks.addFirst("Urgent");
        System.out.println(tasks.removeFirst());
        System.out.println(tasks);
    }
}
