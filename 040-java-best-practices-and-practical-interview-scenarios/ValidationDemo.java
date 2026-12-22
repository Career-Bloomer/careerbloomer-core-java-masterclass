public class ValidationDemo {
    public static void main(String[] args) throws Exception {
        Order valid = new Order("A", 2);
        System.out.println(valid.quantity());
        try {
            new Order("B", -1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    record Order(String id, int quantity) {
        Order {
            if (quantity <= 0) throw new IllegalArgumentException("Invalid quantity");
        }
    }
}
