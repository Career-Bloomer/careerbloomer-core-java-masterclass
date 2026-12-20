public class OrderControlRejected {
    public static void main(String[] args) {
        int quantity = 6;
        int unitPrice = 40;
        int availableStock = 5;
        boolean active = true;
        int subtotal = quantity * unitPrice;

        if (active && quantity > 0 && quantity <= availableStock) {
            int discount = subtotal >= 100 ? 10 : 0;
            System.out.println("Total: " + (subtotal - discount));
            for (int item = 1; item <= quantity; item++) {
                System.out.println("Packing item " + item);
            }
        } else {
            System.out.println("Order rejected");
        }

        String shippingMode = "STANDARD";
        switch (shippingMode) {
            case "STANDARD" -> System.out.println("Standard delivery");
            case "EXPRESS" -> System.out.println("Express delivery");
            default -> System.out.println("Unknown delivery mode");
        }
    }
}
