import java.io.IOException;
import java.io.StringReader;

public class ExceptionPolicyPractice {
    static void load(String text) throws IOException {
        if (text == null) {
            throw new IllegalArgumentException("Text required");
        }
        try (StringReader reader = new StringReader(text)) {
            if (reader.read() == -1) {
                throw new IOException("Empty input");
            }
            System.out.println("Loaded");
        }
    }

    public static void main(String[] args) {
        for (String value : new String[] {null, "", "Java"}) {
            try {
                load(value);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
