import java.io.IOException;
import java.io.StringReader;

public class DeclaredException {
    static void readClosed() throws IOException {
        StringReader reader = new StringReader("X");
        reader.close();
        reader.read();
    }

    public static void main(String[] args) {
        try {
            readClosed();
        } catch (IOException e) {
            System.out.println("Caller handled reading failure");
        }
    }
}
