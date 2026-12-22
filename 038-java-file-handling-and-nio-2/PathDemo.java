import java.nio.file.Path;

public class PathDemo {
    public static void main(String[] args) throws Exception {
        Path base = Path.of("reports");
        Path target = base.resolve("daily").resolve("summary.txt");
        System.out.println(target.getFileName());
        System.out.println(target.getNameCount());
    }
}
