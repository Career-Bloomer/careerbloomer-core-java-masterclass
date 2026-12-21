public class ValidationDemo {
    static int quantity(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }
        return value;
    }

    public static void main(String[] args) {
        try {
            quantity(-1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(quantity(3));
    }
}
