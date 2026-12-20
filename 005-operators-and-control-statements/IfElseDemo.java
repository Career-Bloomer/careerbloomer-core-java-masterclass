public class IfElseDemo {
    public static void main(String[] args) {
        boolean active = true;
        int quantity = 3;
        int stock = 5;
        if (!active) {
            System.out.println("Inactive product");
        } else if (quantity <= 0) {
            System.out.println("Invalid quantity");
        } else if (quantity > stock) {
            System.out.println("Not enough stock");
        } else {
            System.out.println("Order accepted");
        }
    }
}
