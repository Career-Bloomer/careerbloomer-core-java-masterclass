public class ThrowDemo {
    static void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        System.out.println("Accepted");
    }

    public static void main(String[] args) {
        try {
            validateQuantity(0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        validateQuantity(2);
    }
}
