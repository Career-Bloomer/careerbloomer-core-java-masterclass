public class ConstructorValidation {
    int stock;

    ConstructorValidation(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Negative stock");
        }
        this.stock = stock;
    }

    public static void main(String[] args) {
        System.out.println(new ConstructorValidation(4).stock);
        try {
            new ConstructorValidation(-2);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
