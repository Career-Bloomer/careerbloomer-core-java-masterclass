import java.io.IOException;
import java.io.StringReader;

public class CatchOrDeclare {
    static int firstCharacter() throws IOException {
        try (StringReader reader = new StringReader("B")) {
            return reader.read();
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println((char) firstCharacter());
        } catch (IOException e) {
            System.out.println("Read failed");
        }
        System.out.println("Finished");
    }
}
