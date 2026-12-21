import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OrderingPractice {
    private final String name;
    private final int score;
    OrderingPractice(String name, int score) { this.name = name; this.score = score; }
    public String toString() { return name + ":" + score; }
    public static void main(String[] args) {
        List<OrderingPractice> students = new ArrayList<>();
        students.add(new OrderingPractice("Zara", 90));
        students.add(new OrderingPractice("Ali", 90));
        students.add(new OrderingPractice("Ravi", 70));
        students.sort(Comparator.comparingInt((OrderingPractice s) -> s.score)
                .reversed().thenComparing(s -> s.name));
        System.out.println(students);
    }
}
