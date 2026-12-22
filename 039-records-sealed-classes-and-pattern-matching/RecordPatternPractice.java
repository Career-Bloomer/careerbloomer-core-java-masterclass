public class RecordPatternPractice {
    public static void main(String[] args) throws Exception {
        Object point = new Point(3, 4);
        String result = switch (point) {
            case Point(int x, int y) -> "Sum=" + (x + y);
            default -> "Unknown";
        };
        System.out.println(result);
    }
    record Point(int x, int y) {}
}
