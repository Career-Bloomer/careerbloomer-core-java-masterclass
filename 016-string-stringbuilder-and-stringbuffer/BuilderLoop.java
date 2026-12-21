public class BuilderLoop {
    public static void main(String[] args) {
        StringBuilder result = new StringBuilder();
        for (int i = 1; i <= 3; i++) {
            if (i > 1) {
                result.append(", ");
            }
            result.append(i);
        }
        System.out.println(result.toString());
    }
}
