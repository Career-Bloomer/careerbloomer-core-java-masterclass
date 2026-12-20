public class OrderScenario {
    public static void main(String[] args) {
        // A customer wants to order a product.
        int quantity = 3;
        int availableStock = 5;
        boolean active = true;
        int unitPrice = 40;
        String shippingMode = "STANDARD";

        // Calculate, validate, pack, choose delivery.
        System.out.println(quantity * unitPrice);
    }
}
