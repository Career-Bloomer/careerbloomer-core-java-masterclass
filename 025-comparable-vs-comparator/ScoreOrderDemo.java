import java.util.ArrayList;
import java.util.List;

public class ScoreOrderDemo implements Comparable<ScoreOrderDemo> {
    private final int score;
    ScoreOrderDemo(int score) { this.score = score; }
    @Override
    public int compareTo(ScoreOrderDemo other) {
        return Integer.compare(score, other.score);
    }
    public String toString() { return String.valueOf(score); }
    public static void main(String[] args) {
        List<ScoreOrderDemo> scores = new ArrayList<>();
        scores.add(new ScoreOrderDemo(80));
        scores.add(new ScoreOrderDemo(60));
        scores.sort(null);
        System.out.println(scores);
    }
}
