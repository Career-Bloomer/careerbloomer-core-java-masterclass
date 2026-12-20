public class OrderConditionDemo {
    public static void main(String[] args) {
        boolean active = true;
        int quantity = 3;
        int stock = 5;
        if (active && quantity > 0 && quantity <= stock) {
            System.out.println("Order accepted");
        } else {
            System.out.println("Order rejected");
        }
    }
}
