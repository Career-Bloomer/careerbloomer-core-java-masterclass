import java.nio.file.Files;

public class DirectoryPractice {
    public static void main(String[] args) throws Exception {
        var dir = Files.createTempDirectory("cb-");
        var a = dir.resolve("a.txt");
        var b = dir.resolve("b.txt");
        try {
            Files.writeString(a, "A");
            Files.writeString(b, "B");
            try (var paths = Files.list(dir)) {
                System.out.println(paths.map(p -> p.getFileName().toString()).sorted().toList());
            }
        } finally {
            Files.deleteIfExists(a);
            Files.deleteIfExists(b);
            Files.deleteIfExists(dir);
        }
    }
}
