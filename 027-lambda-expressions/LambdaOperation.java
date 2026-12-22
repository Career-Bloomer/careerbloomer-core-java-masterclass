import java.util.function.IntBinaryOperator;

public class LambdaOperation {
    public static void main(String[] args) throws Exception {
        IntBinaryOperator add = (a, b) -> a + b;
        IntBinaryOperator multiply = (a, b) -> a * b;
        System.out.println(add.applyAsInt(4, 3));
        System.out.println(multiply.applyAsInt(4, 3));
    }
}
