import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class ListChoicePractice {
    public static void main(String[] args) {
        List<String> products = new ArrayList<>(List.of("Pen", "Book"));
        Deque<String> tasks = new LinkedList<>();
        tasks.addLast(products.get(1));
        tasks.addFirst(products.get(0));
        System.out.println(tasks.removeFirst());
        System.out.println(tasks.removeFirst());
    }
}
