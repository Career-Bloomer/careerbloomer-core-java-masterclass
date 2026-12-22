import java.util.function.Function;

public class FunctionDemo {
    public static void main(String[] args) throws Exception {
        Function<String, String> trim = String::trim;
        Function<String, Integer> length = String::length;
        Function<String, Integer> cleanLength = trim.andThen(length);
        System.out.println(cleanLength.apply("  Java  "));
    }
}
