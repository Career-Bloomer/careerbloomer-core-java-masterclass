import java.nio.file.Files;
import java.nio.charset.StandardCharsets;

public class TextFileDemo {
    public static void main(String[] args) throws Exception {
        var file = Files.createTempFile("cb-", ".txt");
        try {
            Files.writeString(file, "Java 21", StandardCharsets.UTF_8);
            System.out.println(Files.readString(file, StandardCharsets.UTF_8));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
