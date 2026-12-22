import java.nio.file.Files;
import java.nio.charset.StandardCharsets;

public class ManagedFileStream {
    public static void main(String[] args) throws Exception {
        var file = Files.createTempFile("cb-", ".txt");
        try {
            Files.writeString(file, "Pen\nBook\nBag", StandardCharsets.UTF_8);
            try (var lines = Files.lines(file, StandardCharsets.UTF_8)) {
                System.out.println(lines.filter(s -> s.length() >= 4).count());
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
