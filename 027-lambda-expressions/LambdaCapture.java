import java.util.function.IntUnaryOperator;

public class LambdaCapture {
    public static void main(String[] args) throws Exception {
        int discount = 10;
        IntUnaryOperator price = amount -> amount - discount;
        System.out.println(price.applyAsInt(100));
        System.out.println(price.applyAsInt(80));
    }
}
