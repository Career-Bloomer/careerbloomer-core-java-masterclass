import java.util.Locale;

public class StringOperations {
    public static void main(String[] args) {
        String text = "  Java Basics  ";
        String clean = text.strip();
        System.out.println(clean.length());
        System.out.println(clean.substring(0, 4));
        System.out.println(clean.toUpperCase(Locale.ROOT));
    }
}
