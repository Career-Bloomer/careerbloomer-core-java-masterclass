import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InterviewPractice {
    public static void main(String[] args) throws Exception {
        List<String> events = List.of("A", "B", "A", "C", "B");
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String event : events) {
            counts.merge(event, 1, Integer::sum);
        }
        System.out.println(counts);
    }
}
