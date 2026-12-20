public class ArithmeticDemo {
    public static void main(String[] args) {
        int sum = 7 + 3;
        int difference = 7 - 3;
        int product = 7 * 3;
        int quotient = 7 / 3;
        int remainder = 7 % 3;
        System.out.println(remainder); // 1

        int quantity = 3;
        int unitPrice = 40;
        int subtotal = quantity * unitPrice;
        System.out.println(subtotal); // 120
        System.out.println(5 / 2);    // 2
        System.out.println(5 / 2.0);  // 2.5
        // For financial calculations, consider BigDecimal.
    }
}
