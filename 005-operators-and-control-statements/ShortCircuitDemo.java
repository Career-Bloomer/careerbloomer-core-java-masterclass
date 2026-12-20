public class ShortCircuitDemo {
    public static void main(String[] args) {
        boolean active = false;
        int quantity = 3;
        // Java stops evaluating AND at the false operand.
        boolean accepted = active && quantity > 0;
        // quantity > 0 is not evaluated in this expression.
        System.out.println(accepted); // false
    }
}
