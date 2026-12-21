import java.io.IOException;
import java.io.StringReader;

public class CheckedReadDemo {
    public static void main(String[] args) {
        StringReader reader = new StringReader("A");
        reader.close();
        try {
            reader.read();
        } catch (IOException e) {
            System.out.println("Read failed");
        }
    }
}
